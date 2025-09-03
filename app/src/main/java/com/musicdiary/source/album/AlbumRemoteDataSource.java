package com.musicdiary.source.album;

import androidx.annotation.NonNull;

import com.musicdiary.model.album.Album;
import com.musicdiary.model.album.AlbumResponse;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.album.AlbumRemoteCallback;
import com.musicdiary.service.MusicAPIService;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.utils.Constants;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AlbumRemoteDataSource extends BaseAlbumRemoteDataSource {
    private final MusicAPIService musicAPIService;
    private final String apiKey;

    public AlbumRemoteDataSource(String apiKey) {
        this.musicAPIService = ServiceLocator.getInstance().getMusicAPIService();
        this.apiKey = apiKey;
    }

    public void getAlbumsByArtist(Artist artist, String userId, AlbumRemoteCallback albumCallback) {

        if (artist == null) {
            albumCallback.onFailure(new Exception("No artist selected"));
            return;
        }


        Call<AlbumResponse> albumResponseCall = musicAPIService.getAlbumsByArtist(artist.getIdArtist(), apiKey);
        albumResponseCall.enqueue(new Callback<AlbumResponse>() {
            @Override
            public void onResponse(@NonNull Call<AlbumResponse> call,
                                   @NonNull Response<AlbumResponse> response) {


                if (response.body() != null && response.isSuccessful()) {
                    List<Album> albums = response.body().getAlbums();
                    albums.forEach(a -> {
                        a.setUidArtist(artist.getUid());
                        a.setUserId(userId);
                    });
                    albumCallback.onSuccess(new AlbumResponse(albums));

                } else {
                    albumCallback.onFailure(new Exception(Constants.API_KEY_ERROR));
                }
            }

            @Override
            public void onFailure(@NonNull Call<AlbumResponse> call, @NonNull Throwable t) {
                albumCallback.onFailure(new Exception(Constants.RETROFIT_ERROR));
            }
        });
    }
}
