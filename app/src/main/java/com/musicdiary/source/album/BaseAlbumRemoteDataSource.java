package com.musicdiary.source.album;

import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.album.AlbumRemoteCallback;

public abstract class BaseAlbumRemoteDataSource {

    public abstract void getAlbumsByArtist(Artist artist, String userId, AlbumRemoteCallback albumRemoteCallback);
}
