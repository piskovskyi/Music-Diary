package com.musicdiary.repository.artist;

import com.musicdiary.model.artist.Artist;

import java.util.List;

public interface ArtistLocalCallback {

    void onSuccess(List<Artist> artists);
    void onFailure(Exception exception);

}
