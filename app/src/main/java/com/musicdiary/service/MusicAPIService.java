package com.musicdiary.service;

import com.musicdiary.BuildConfig;
import com.musicdiary.model.album.AlbumResponse;
import com.musicdiary.model.artist.ArtistResponse;
import com.musicdiary.model.trend.TrendResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

public interface MusicAPIService {

    @GET("https://www.theaudiodb.com/api/v1/json/" + BuildConfig.MUSIC_API_KEY + "/search.php")
    Call<ArtistResponse> getArtistsByName(
            @Query("s") String name,
            @Header("Authorization") String apiKey);


    @GET("https://www.theaudiodb.com/api/v1/json/" + BuildConfig.MUSIC_API_KEY + "/album.php")
    Call<AlbumResponse> getAlbumsByArtist(
            @Query("i") String idArtist,
            @Header("Authorization") String apiKey);


    @GET("https://www.theaudiodb.com/api/v1/json/" + BuildConfig.MUSIC_API_KEY + "/trending.php")
    Call<TrendResponse> getTrends(
            @Query("country") String country,
            @Query("type") String type,
            @Query("format") String format);

}
