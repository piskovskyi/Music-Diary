package com.musicdiary.source.artist;

import com.musicdiary.repository.artist.ArtistRemoteCallback;

public abstract class BaseArtistRemoteDataSource {
    public abstract void getArtistsByName(String name, ArtistRemoteCallback artistRemoteCallback);
}
