package com.musicdiary.model.artist;

import java.util.List;

public class ArtistResponse {

    public List<Artist> artists;

    public ArtistResponse(){}

    public ArtistResponse(List<Artist> artists) {
        this.artists = artists;
    }

    public List<Artist> getArtists() {
        return artists;
    }

    public void setArtists(List<Artist> artists) {
        this.artists = artists;
    }
}
