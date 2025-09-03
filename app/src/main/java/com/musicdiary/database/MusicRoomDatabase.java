package com.musicdiary.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.musicdiary.model.album.Album;
import com.musicdiary.model.article.Article;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.trend.Trend;
import com.musicdiary.model.user.User;
import com.musicdiary.utils.Constants;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Article.class, User.class, Artist.class, Album.class, Trend.class}, version = Constants.DATABASE_VERSION, exportSchema = true)
public abstract class MusicRoomDatabase extends RoomDatabase {

    public abstract ArticleDao newsDao();
    public abstract UserDao userDao();
    public abstract ArtistDao artistDao();
    public abstract AlbumDao albumDao();
    public abstract TrendDao trendDao();

    private static volatile MusicRoomDatabase INSTANCE;

    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

    public static MusicRoomDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (RoomDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    MusicRoomDatabase.class, Constants.ARTICLES_DATABASE)
                            .allowMainThreadQueries().build();
                }
            }
        }
        return INSTANCE;
    }
}


