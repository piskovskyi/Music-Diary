package com.musicdiary.source.artist;

import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.artist.ArtistLocalCallback;

public abstract class BaseArtistLocalDataSource {
    public abstract void getArtists(String userId, ArtistLocalCallback artistLocalCallback);

    public abstract void getArtistsByName(String name, String userId, ArtistLocalCallback artistLocalCallback);

    public abstract void updateArtist(Artist artist, BaseOperationCallback operationLocalCallback);

    public abstract void insertArtist(Artist artist, BaseOperationCallback operationLocalCallback);

    public abstract void deleteArtist(Artist artist, BaseOperationCallback operationLocalCallback);

}
