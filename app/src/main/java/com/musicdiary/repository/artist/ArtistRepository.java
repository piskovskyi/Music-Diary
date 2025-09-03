package com.musicdiary.repository.artist;

import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.artist.ArtistResponse;
import com.musicdiary.model.Result;
import com.musicdiary.repository.OperationCallback;
import com.musicdiary.repository.RepositoryCallback;
import com.musicdiary.source.artist.BaseArtistLocalDataSource;
import com.musicdiary.source.artist.BaseArtistRemoteDataSource;

import java.util.List;

public class ArtistRepository{

    private final BaseArtistRemoteDataSource artistRemoteDataSource;
    private final BaseArtistLocalDataSource artistLocalDataSource;

    public ArtistRepository(BaseArtistRemoteDataSource artistRemoteDataSource,
                            BaseArtistLocalDataSource artistLocalDataSource) {

        this.artistRemoteDataSource = artistRemoteDataSource;
        this.artistLocalDataSource = artistLocalDataSource;
    }

    public void searchArtist(String name, boolean isConnected, String userId, RepositoryCallback repositoryCallback) { //return artistSearchMutableLiveData;
        if (isConnected) {
            artistRemoteDataSource.getArtistsByName(name, new ArtistRemoteCallbackAdapter(repositoryCallback));
        } else {
            artistLocalDataSource.getArtistsByName(name, userId, new ArtistLocalCallbackAdapter(repositoryCallback));
        }
    }

    public void getArtists(String name, String userId, RepositoryCallback repositoryCallback) { // return artistAllMutableLiveData;
        artistLocalDataSource.getArtistsByName(name, userId, new ArtistLocalCallbackAdapter(repositoryCallback));


    }

    public void insertArtist(Artist artist, RepositoryCallback repositoryCallback) { // return artistAllMutableLiveData;
        artistLocalDataSource.insertArtist(artist, new OperationCallback(repositoryCallback));

    }

    public void updateArtist(Artist artist, RepositoryCallback repositoryCallback) { // return artistAllMutableLiveData;
        artistLocalDataSource.updateArtist(artist, new OperationCallback(repositoryCallback));
    }

    public void deleteArtist(Artist artist, RepositoryCallback repositoryCallback) {
        artistLocalDataSource.deleteArtist(artist, new OperationCallback(repositoryCallback));
    }

    
    
    

    private static class ArtistLocalCallbackAdapter implements ArtistLocalCallback {
        private final RepositoryCallback repositoryCallback;

        public ArtistLocalCallbackAdapter(RepositoryCallback repositoryCallback) {
            this.repositoryCallback = repositoryCallback;
        }

        @Override
        public void onSuccess(List<Artist> artists) {
            Result.ArtistSuccess result = new Result.ArtistSuccess(new ArtistResponse(artists));
            repositoryCallback.onComplete(result);
        }

        @Override
        public void onFailure(Exception exception) {
            Result.Error resultError = new Result.Error(exception.getMessage());
            repositoryCallback.onComplete(resultError);
        }
    }


    private static class ArtistRemoteCallbackAdapter implements ArtistRemoteCallback {
        private final RepositoryCallback repositoryCallback;

        public ArtistRemoteCallbackAdapter(RepositoryCallback repositoryCallback) {
            this.repositoryCallback = repositoryCallback;
        }

        @Override
        public void onSuccess(ArtistResponse artistResponse) {
            Result.ArtistSuccess result = new Result.ArtistSuccess(artistResponse);
            repositoryCallback.onComplete(result);
        }

        @Override
        public void onFailure(Exception exception) {
            Result.Error resultError = new Result.Error(exception.getMessage());
            repositoryCallback.onComplete(resultError);
        }
    }
    
}