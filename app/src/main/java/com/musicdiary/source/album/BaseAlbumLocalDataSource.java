package com.musicdiary.source.album;

import com.musicdiary.model.album.Album;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.album.AlbumLocalCallback;

import java.util.List;

public abstract class BaseAlbumLocalDataSource {

    public abstract void getAlbumsByArtist(Artist artist, String userId, AlbumLocalCallback albumCallback);

    public abstract void getAlbumsInDiary(String userId, AlbumLocalCallback albumCallback);

    public abstract void getAlbumsInDiaryByArtist(Artist artist, String userId, AlbumLocalCallback albumCallback);

    public abstract void updateAlbum(Album album, BaseOperationCallback operationCallback);

    public abstract void insertAlbum(Album album, BaseOperationCallback operationCallback);

    public abstract void insertAlbums(List<Album> albums, BaseOperationCallback operationCallback);

    public abstract void deleteAlbum(Album album, BaseOperationCallback operationCallback);

}
