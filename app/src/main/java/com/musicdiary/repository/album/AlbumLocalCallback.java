package com.musicdiary.repository.album;

import com.musicdiary.model.album.Album;

import java.util.List;

public interface AlbumLocalCallback {

    void onSuccess(List<Album> albumResponse);

    void onFailure(Exception exception);

}

