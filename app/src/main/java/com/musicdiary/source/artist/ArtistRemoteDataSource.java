package com.musicdiary.source.artist;

import android.util.Log;

import androidx.annotation.NonNull;

import com.musicdiary.model.artist.ArtistResponse;
import com.musicdiary.repository.artist.ArtistRemoteCallback;
import com.musicdiary.service.MusicAPIService;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.utils.Constants;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ArtistRemoteDataSource extends BaseArtistRemoteDataSource {
    private final MusicAPIService musicAPIService;
    private final String apiKey;

    public ArtistRemoteDataSource(String apiKey) {
        this.musicAPIService = ServiceLocator.getInstance().getMusicAPIService();
        this.apiKey = apiKey;
    }

    public void getArtistsByName(String name, ArtistRemoteCallback artistRemoteCallback) {
        Call<ArtistResponse> artistResponseCall = musicAPIService.getArtistsByName(name, apiKey);

        artistResponseCall.enqueue(new Callback<ArtistResponse>() {
            @Override
            public void onResponse(@NonNull Call<ArtistResponse> call,
                                   @NonNull Response<ArtistResponse> response) {

                Log.d("RESPONSE", "RESPONSE");

                if (response.body() != null && response.isSuccessful()) {
                    artistRemoteCallback.onSuccess(response.body());

                } else {
                    artistRemoteCallback.onFailure(new Exception(Constants.API_KEY_ERROR));
                }
            }

            @Override
            public void onFailure(@NonNull Call<ArtistResponse> call, @NonNull Throwable t) {
                artistRemoteCallback.onFailure(new Exception(Constants.RETROFIT_ERROR));
            }
        });
    }
}
