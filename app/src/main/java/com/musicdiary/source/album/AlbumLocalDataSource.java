package com.musicdiary.source.album;

import com.musicdiary.database.AlbumDao;
import com.musicdiary.database.MusicRoomDatabase;
import com.musicdiary.model.album.Album;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.album.AlbumLocalCallback;
import com.musicdiary.utils.Constants;

import java.util.List;
import java.util.stream.Collectors;

public class AlbumLocalDataSource extends BaseAlbumLocalDataSource {
    private final AlbumDao albumDao;

    public AlbumLocalDataSource(MusicRoomDatabase musicRoomDatabase) {
        this.albumDao = musicRoomDatabase.albumDao();
    }


    public void getAlbumsByArtist(Artist artist, String userId, AlbumLocalCallback albumCallback) {
        if (artist == null) {
            albumCallback.onFailure(new Exception("No artist selected"));
            return;
        }

        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            // "%" symbols are required by LIKE SQL syntax to search a substring in any position
            // within another string
            List<Album> found = albumDao.getAlbumsByArtist("%" + artist.getUid() + "%", userId);
            albumCallback.onSuccess(found);
        });
    }


    public void getAlbumsInDiary(String userId, AlbumLocalCallback albumCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            List<Album> found = albumDao.getAlbumsInDiary(userId);
            albumCallback.onSuccess(found);
        });
    }


    public void getAlbumsInDiaryByArtist(Artist artist, String userId, AlbumLocalCallback albumCallback) {
        if (artist == null) {
            albumCallback.onFailure(new Exception("No artist specified"));
            return;
        }

        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            // "%" symbols are required by LIKE SQL syntax to search a substring in any position
            // within another string
            List<Album> found = albumDao.getAlbumsInDiaryByArtist("%" + artist.getUid() + "%", userId);
            albumCallback.onSuccess(found);
        });
    }


    public void updateAlbum(Album album, BaseOperationCallback operationCallback) {
        int rowUpdatedCounter = albumDao.updateAlbum(album);

        // It means that the update succeeded because only one row had to be updated
        if (rowUpdatedCounter == 1) {
            operationCallback.onSuccess();
        } else {
            operationCallback.onFailure(new Exception(Constants.UNEXPECTED_ERROR));
        }
    }

    public void insertAlbum(Album album, BaseOperationCallback operationCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            // Reads the news from the database
            List<Album> allAlbums = albumDao.getAll(album.getUserId());

            if (allAlbums.contains(album)) {
                operationCallback.onFailure(new Exception("Album already in the list."));
            } else {
                Long id = albumDao.insert(album);
                album.setUid(id);
                allAlbums.add(album);
                operationCallback.onSuccess();
            }
        });
    }


    public void insertAlbums(List<Album> albums, BaseOperationCallback operationCallback) {
        if (!albums.isEmpty()) { // Authorizes to get the userId from the first element
            MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
                List<Album> allAlbums = albumDao.getAlbumsByArtist("%" + albums.get(0).getUidArtist() + "%", albums.get(0).getUserId());
                List<Album> albumsToInsert = albums.stream().filter(a -> !allAlbums.contains(a)).collect(Collectors.toList());
                List<Long> ids = albumDao.insertAllList(albumsToInsert);
                for (int i = 0; i < albumsToInsert.size(); i++) {
                    albumsToInsert.get(i).setUid(ids.get(i));
                }
                allAlbums.addAll(albumsToInsert);
                operationCallback.onSuccess();
            });
        }
    }

    public void deleteAlbum(Album album, BaseOperationCallback operationCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            int rowDeletedCounter = albumDao.delete(album);

            // It means that the update succeeded because only one row had to be updated
            if (rowDeletedCounter == 1) {
                operationCallback.onSuccess();
                //albumCallback.onSuccessInDiaryFromLocal(albumDao.getAlbumsInDiaryByArtist("" + album.getUidArtist(), album.getUserId())); ////

            } else {
                operationCallback.onFailure(new Exception(Constants.UNEXPECTED_ERROR));
            }
        });
    }

}
