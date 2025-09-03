package com.musicdiary.repository.album;

import com.musicdiary.model.album.Album;
import com.musicdiary.model.album.AlbumResponse;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.repository.OperationCallback;
import com.musicdiary.repository.RepositoryCallback;
import com.musicdiary.source.album.BaseAlbumLocalDataSource;
import com.musicdiary.source.album.BaseAlbumRemoteDataSource;

import java.util.List;

public class AlbumRepository{
    private final BaseAlbumRemoteDataSource albumRemoteDataSource;
    private final BaseAlbumLocalDataSource albumLocalDataSource;

    public AlbumRepository(BaseAlbumRemoteDataSource albumRemoteDataSource,
                           BaseAlbumLocalDataSource albumLocalDataSource) {

        this.albumRemoteDataSource = albumRemoteDataSource;
        this.albumLocalDataSource = albumLocalDataSource;
    }

    public void getAlbumsByArtist(Artist artist, boolean isConnected, String userId, RepositoryCallback repositoryCallback) {
        if (isConnected && artist != null) {
            albumRemoteDataSource.getAlbumsByArtist(artist, userId, new AlbumRemoteCallback() {
                @Override
                public void onSuccess(AlbumResponse albumResponse) {
                    insertAlbums(albumResponse.albums, result -> {
                        // Retrieves albums from local DataSource independently of the result of insert operation.
                        albumLocalDataSource.getAlbumsByArtist(artist, userId, new AlbumLocalCallbackAdapter(repositoryCallback));
                    });
                }

                @Override
                public void onFailure(Exception exception) {
                    albumLocalDataSource.getAlbumsByArtist(artist, userId, new AlbumLocalCallbackAdapter(repositoryCallback));
                }
            });
        }
        else {
            albumLocalDataSource.getAlbumsByArtist(artist, userId, new AlbumLocalCallbackAdapter(repositoryCallback));
        }
    }


    public void getInDiaryAlbums(String userId, RepositoryCallback repositoryCallback) {
        albumLocalDataSource.getAlbumsInDiary(userId, new AlbumLocalCallbackAdapter(repositoryCallback));
    }

    public void getInDiaryAlbumsByArtist(Artist artist, String userId, RepositoryCallback repositoryCallback) {
        albumLocalDataSource.getAlbumsInDiaryByArtist(artist, userId, new AlbumLocalCallbackAdapter(repositoryCallback));
    }


    public void insertAlbum(Album album, RepositoryCallback repositoryCallback) {
        albumLocalDataSource.insertAlbum(album, new OperationCallback(repositoryCallback));
    }

    public void insertAlbums(List<Album> albums, RepositoryCallback repositoryCallback) {
        albumLocalDataSource.insertAlbums(albums, new OperationCallback(repositoryCallback));
    }

    public void updateAlbum(Album album, RepositoryCallback repositoryCallback) {
        albumLocalDataSource.updateAlbum(album, new OperationCallback(repositoryCallback));
    }

    public void deleteAlbum(Album album, RepositoryCallback repositoryCallback) {
        albumLocalDataSource.deleteAlbum(album, new OperationCallback(repositoryCallback));
    }


    // Adapter pattern

    private static class AlbumLocalCallbackAdapter implements AlbumLocalCallback {
        private final RepositoryCallback repositoryCallback;

        public AlbumLocalCallbackAdapter(RepositoryCallback repositoryCallback) {
            this.repositoryCallback = repositoryCallback;
        }

        @Override
        public void onSuccess(List<Album> albums) {
            Result.AlbumSuccess result = new Result.AlbumSuccess(new AlbumResponse(albums));
            repositoryCallback.onComplete(result);
        }

        @Override
        public void onFailure(Exception exception) {
            Result.Error resultError = new Result.Error(exception.getMessage());
            repositoryCallback.onComplete(resultError);
        }
    }

}