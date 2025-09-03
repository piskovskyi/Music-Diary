package com.musicdiary.model.album;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AlbumResponse {

    @SerializedName("album")
    public List<Album> albums;

    public AlbumResponse(){}

    public AlbumResponse(List<Album> albums) {
        this.albums = albums;
    }

    public List<Album> getAlbums() {
        return albums;
    }

    public void setAlbums(List<Album> albums) {
        this.albums = albums;
    }
}
