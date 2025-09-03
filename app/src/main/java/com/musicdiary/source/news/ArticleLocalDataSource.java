package com.musicdiary.source.news;

import com.musicdiary.database.ArticleDao;
import com.musicdiary.database.MusicRoomDatabase;
import com.musicdiary.model.article.Article;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.news.ArticleLocalCallback;
import com.musicdiary.utils.Constants;
import com.musicdiary.utils.SharedPreferencesUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ArticleLocalDataSource extends BaseArticleLocalDataSource {
    private final ArticleDao articleDAO;
    private final SharedPreferencesUtil sharedPreferencesUtil;

    public ArticleLocalDataSource(MusicRoomDatabase musicRoomDatabase, SharedPreferencesUtil sharedPreferencesUtil) {
        this.articleDAO = musicRoomDatabase.newsDao();
        this.sharedPreferencesUtil = sharedPreferencesUtil;
    }

    /**
     * Gets the news from the local database.
     * The method is executed with an ExecutorService defined in NewsRoomDatabase class
     * because the database access cannot been executed in the main thread.
     */
    @Override
    public void getArticles(String userId, ArticleLocalCallback articleLocalCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> articleLocalCallback.onSuccess(articleDAO.getAll(userId)));
    }


    @Override
    public void getArticlesByArtists(List<Artist> artists, String userId, ArticleLocalCallback articleLocalCallback) {
        if (artists != null && !artists.isEmpty()) {
            List<Long> ids = new ArrayList<>();
            artists.forEach(a -> ids.add(a.getUid()));
            MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
                List<Article> articles = articleDAO.getAll(userId, ids);
                articleLocalCallback.onSuccess(articles);
            });
        }
    }


    @Override
    public void updateArticle(Article article, BaseOperationCallback operationCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            int rowUpdatedCounter = articleDAO.updateArticle(article);

            // It means that the update succeeded because only one row had to be updated
            if (rowUpdatedCounter == 1) {
                operationCallback.onSuccess();
            } else {
                operationCallback.onFailure(new Exception(Constants.UNEXPECTED_ERROR));
            }
        });
    }


    /**
     * Saves the news in the local database.
     * The method is executed with an ExecutorService defined in NewsRoomDatabase class
     * because the database access cannot been executed in the main thread.
     * @param articles the list of news to be written in the local database.
     */
    @Override
    public void insertArticles(List<Article> articles, BaseOperationCallback operationCallback) {
        if (articles != null && !articles.isEmpty()) {
            MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
                // Reads the news from the database
                List<Article> allArticles = articleDAO.getAll(articles.get(0).getUserId()); // Authorized as articles is not empty
                List<Article> articlesToInsert = articles.stream().filter(a -> !allArticles.contains(a)).collect(Collectors.toList());
                List<Long> ids = articleDAO.insertAllList(articlesToInsert);

                if (ids.size() == articlesToInsert.size()) {
                    sharedPreferencesUtil.writeStringData(Constants.SHARED_PREFERENCES_FILENAME,
                            Constants.SHARED_PREFERENCES_LAST_UPDATE, String.valueOf(System.currentTimeMillis()));
                    operationCallback.onSuccess();
                }
                else {
                    operationCallback.onFailure(new Exception("Not all articles were inserted"));
                }
            });
        }
    }
}
