package com.musicdiary.service;

import android.app.Application;
import android.util.Log;

import com.musicdiary.BuildConfig;
import com.musicdiary.database.MusicRoomDatabase;
import com.musicdiary.repository.album.AlbumRepository;
import com.musicdiary.repository.artist.ArtistRepository;
import com.musicdiary.repository.news.ArticleRepository;
import com.musicdiary.repository.trend.TrendRepository;
import com.musicdiary.repository.user.UserRepository;
import com.musicdiary.source.album.AlbumLocalDataSource;
import com.musicdiary.source.album.AlbumRemoteDataSource;
import com.musicdiary.source.album.BaseAlbumLocalDataSource;
import com.musicdiary.source.album.BaseAlbumRemoteDataSource;
import com.musicdiary.source.artist.ArtistLocalDataSource;
import com.musicdiary.source.artist.ArtistRemoteDataSource;
import com.musicdiary.source.artist.BaseArtistLocalDataSource;
import com.musicdiary.source.artist.BaseArtistRemoteDataSource;
import com.musicdiary.source.news.ArticleLocalDataSource;
import com.musicdiary.source.news.ArticleMockDataSource;
import com.musicdiary.source.news.ArticleRemoteDataSource;
import com.musicdiary.source.news.BaseArticleLocalDataSource;
import com.musicdiary.source.news.BaseArticleRemoteDataSource;
import com.musicdiary.source.trend.BaseTrendLocalDataSource;
import com.musicdiary.source.trend.BaseTrendRemoteDataSource;
import com.musicdiary.source.trend.TrendLocalDataSource;
import com.musicdiary.source.trend.TrendRemoteDataSource;
import com.musicdiary.source.user.BaseUserAuthRemoteDataSource;
import com.musicdiary.source.user.BaseUserLocalDataSource;
import com.musicdiary.source.user.UserAuthRemoteDataSource;
import com.musicdiary.source.user.UserLocalDataSource;
import com.musicdiary.utils.Constants;
import com.musicdiary.utils.JSONParseUtil;
import com.musicdiary.utils.SharedPreferencesUtil;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.converter.gson.GsonConverterFactory;

import retrofit2.Retrofit;

public class ServiceLocator {

    private static volatile ServiceLocator INSTANCE = null;

    private ServiceLocator() {}

    public static ServiceLocator getInstance() {
        if (INSTANCE == null) {
            synchronized (ServiceLocator.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ServiceLocator();
                }
            }
        }

        return INSTANCE;
    }

    final HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
    final OkHttpClient client = new OkHttpClient.Builder()
            .addInterceptor(chain -> {
                logging.setLevel(HttpLoggingInterceptor.Level.BASIC);
                Request request = chain.request().newBuilder()
                        .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")
                        .build();
                Log.d("REQUEST", request.url().toString());
                return chain.proceed(request);
            })
            .build();

    public NewsAPIService getNewsAPIService() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.NEWS_API_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create()).build();

        return retrofit.create(NewsAPIService.class);
    }

    public MusicAPIService getMusicAPIService() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://www.theaudiodb.com/api/v1/json/2/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create()).build();

        return retrofit.create(MusicAPIService.class);
    }


    public MusicRoomDatabase getDatabase(Application application) {
        return MusicRoomDatabase.getDatabase(application);
    }


    public ArticleRepository getArticleRepository(Application application, boolean debugMode) {
        BaseArticleRemoteDataSource newsRemoteDataSource;
        BaseArticleLocalDataSource newsLocalDataSource;
        BaseArtistLocalDataSource artistLocalDataSource;
        SharedPreferencesUtil sharedPreferencesUtil = new SharedPreferencesUtil(application);

        if (debugMode) {
            JSONParseUtil jsonParseUtil = new JSONParseUtil(application);
            newsRemoteDataSource = new ArticleMockDataSource(jsonParseUtil);
        }
        else {
            newsRemoteDataSource = new ArticleRemoteDataSource(BuildConfig.NEWS_API_KEY);
        }

        newsLocalDataSource = new ArticleLocalDataSource(getDatabase(application), sharedPreferencesUtil);
        artistLocalDataSource = new ArtistLocalDataSource(getDatabase(application));

        return new ArticleRepository(newsRemoteDataSource, newsLocalDataSource, artistLocalDataSource);
    }


    public UserRepository getUserRepository(Application application) {
        BaseUserAuthRemoteDataSource userRemoteAuthenticationDataSource =
                new UserAuthRemoteDataSource();

        BaseUserLocalDataSource userLocalDataSource =
                new UserLocalDataSource(getDatabase(application));


        return new UserRepository(userRemoteAuthenticationDataSource, userLocalDataSource);
    }

    public ArtistRepository getArtistRepository(Application application) {
        BaseArtistRemoteDataSource artistRemoteDataSource;
        BaseArtistLocalDataSource artistLocalDataSource;

        artistRemoteDataSource = new ArtistRemoteDataSource("2");
        artistLocalDataSource = new ArtistLocalDataSource(getDatabase(application));

        return new ArtistRepository(artistRemoteDataSource, artistLocalDataSource);
    }


    public AlbumRepository getAlbumRepository(Application application) {
        BaseAlbumRemoteDataSource albumRemoteDataSource;
        BaseAlbumLocalDataSource albumLocalDataSource;

        albumRemoteDataSource = new AlbumRemoteDataSource("2");
        albumLocalDataSource = new AlbumLocalDataSource(getDatabase(application));

        return new AlbumRepository(albumRemoteDataSource, albumLocalDataSource);
    }


    public TrendRepository getTrendRepository(Application application) {
        BaseTrendRemoteDataSource trendRemoteDataSource;
        BaseTrendLocalDataSource trendLocalDataSource;

        trendRemoteDataSource = new TrendRemoteDataSource();
        trendLocalDataSource = new TrendLocalDataSource(getDatabase(application));

        return new TrendRepository(trendRemoteDataSource, trendLocalDataSource);
    }

}
