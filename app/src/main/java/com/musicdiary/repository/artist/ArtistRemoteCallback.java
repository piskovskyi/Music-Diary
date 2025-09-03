package com.musicdiary.repository.artist;

import com.musicdiary.model.artist.ArtistResponse;

public interface ArtistRemoteCallback {

    void onSuccess(ArtistResponse artistResponse);
    void onFailure(Exception exception);


}
