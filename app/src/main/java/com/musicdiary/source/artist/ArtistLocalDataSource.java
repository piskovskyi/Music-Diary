package com.musicdiary.source.artist;

import com.musicdiary.database.ArtistDao;
import com.musicdiary.database.MusicRoomDatabase;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.artist.ArtistLocalCallback;
import com.musicdiary.utils.Constants;

import java.util.List;

public class ArtistLocalDataSource extends BaseArtistLocalDataSource{
    private final ArtistDao artistDao;

    public ArtistLocalDataSource(MusicRoomDatabase musicRoomDatabase) {
        this.artistDao = musicRoomDatabase.artistDao();
    }

    @Override
    public void getArtists(String userId, ArtistLocalCallback artistLocalCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() ->
                artistLocalCallback.onSuccess(artistDao.getAll(userId)));
    }


    public void getArtistsByName(String name, String userId, ArtistLocalCallback artistLocalCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            // "%" symbols are required by LIKE SQL syntax to search a substring in any position
            // within another string
            artistLocalCallback.onSuccess(artistDao.getArtistsByName("%" + name + "%", userId));
        });
    }



    public void updateArtist(Artist artist, BaseOperationCallback operationCallback) {
        int rowUpdatedCounter = artistDao.updateArtist(artist);

        // It means that the update succeeded because only one row had to be updated
        if (rowUpdatedCounter == 1) {
            operationCallback.onSuccess();
        } else {
            operationCallback.onFailure(new Exception(Constants.UNEXPECTED_ERROR));
        }
    }

    public void insertArtist(Artist artist, BaseOperationCallback operationCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            // Reads the news from the database
            List<Artist> allArtists = artistDao.getAll(artist.getUserId());

            if (allArtists.contains(artist)) {
                operationCallback.onFailure(new Exception("Artist already in the list."));
            } else {
                Long id = artistDao.insert(artist);
                artist.setUid(id);
                allArtists.add(artist);
                operationCallback.onSuccess();
            }
        });
    }

    public void deleteArtist(Artist artist, BaseOperationCallback operationCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            int rowDeletedCounter = artistDao.delete(artist);

            // It means that the update succeeded because only one row had to be updated
            if (rowDeletedCounter == 1) {
                operationCallback.onSuccess();
            } else {
                operationCallback.onFailure(new Exception(Constants.UNEXPECTED_ERROR));
            }
        });
    }

}
