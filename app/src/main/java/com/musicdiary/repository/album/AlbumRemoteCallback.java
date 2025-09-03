package com.musicdiary.repository.album;

import com.musicdiary.model.album.AlbumResponse;

public interface AlbumRemoteCallback {

    void onSuccess(AlbumResponse albumResponse);

    void onFailure(Exception exception);

}

