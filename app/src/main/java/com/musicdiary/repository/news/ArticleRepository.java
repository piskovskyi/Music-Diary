package com.musicdiary.repository.news;

import com.musicdiary.model.article.Article;
import com.musicdiary.model.article.ArticleResponse;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.repository.OperationCallback;
import com.musicdiary.repository.RepositoryCallback;
import com.musicdiary.repository.artist.ArtistLocalCallback;
import com.musicdiary.source.artist.BaseArtistLocalDataSource;
import com.musicdiary.source.news.BaseArticleLocalDataSource;
import com.musicdiary.source.news.BaseArticleRemoteDataSource;
import com.musicdiary.utils.Constants;

import java.util.ArrayList;
import java.util.List;

public class ArticleRepository {

    private final BaseArticleRemoteDataSource articleRemoteDataSource;
    private final BaseArticleLocalDataSource articleLocalDataSource;
    private final BaseArtistLocalDataSource artistLocalDataSource;
    private long lastUpdate;
    private final int articlesPerArtist = 3;

    public ArticleRepository(BaseArticleRemoteDataSource articleRemoteDataSource,
                             BaseArticleLocalDataSource articleLocalDataSource,
                             BaseArtistLocalDataSource artistLocalDataSource) {

        this.articleRemoteDataSource = articleRemoteDataSource;
        this.articleLocalDataSource = articleLocalDataSource;
        this.artistLocalDataSource = artistLocalDataSource;
        lastUpdate = 0;
    }


    public void fetchArticles(String userId, boolean isConnected, String country, int page, RepositoryCallback repositoryCallback) {
        long currentTime = System.currentTimeMillis();

        if (currentTime - lastUpdate > Constants.NEWS_REFRESH_TIMEOUT && isConnected) {
            lastUpdate = currentTime;
            artistLocalDataSource.getArtists(userId, new ArtistLocalCallback() {
                @Override
                public void onSuccess(List<Artist> artists) {
                    fetchRemoteArticles(artists, userId, country, repositoryCallback);
                }

                @Override
                public void onFailure(Exception exception) {
                    articleLocalDataSource.getArticles(userId, new ArticleLocalCallbackAdapter(repositoryCallback));
                }
            });

        } else {
            articleLocalDataSource.getArticles(userId, new ArticleLocalCallbackAdapter(repositoryCallback));
        }
    }


    private void fetchRemoteArticles(List<Artist> artists, String userId, String country, RepositoryCallback repositoryCallback) {
        articleRemoteDataSource.getArticlesByArtists(artists, country, articlesPerArtist, new ArticleRemoteCallback() {
            @Override
            public void onSuccess(ArticleResponse articleResponse) {
                List<Article> articles = articleResponse.articles;
                articles.forEach(a -> a.setUserId(userId));
                insertArticles(articles, result -> articleLocalDataSource.getArticles(userId, new ArticleLocalCallbackAdapter(repositoryCallback, true)));
            }

            @Override
            public void onFailure(Exception exception) {
                articleLocalDataSource.getArticles(userId, new ArticleLocalCallbackAdapter(repositoryCallback));
            }
        });
    }


    public void fetchArticlesByArtist(String userId, String country, int page, boolean isConnected,
                                      Artist artist, RepositoryCallback repositoryCallback) {
        long currentTime = System.currentTimeMillis();

        List<Artist> artists = new ArrayList<>();
        artists.add(artist);

        if (currentTime - lastUpdate > Constants.NEWS_REFRESH_TIMEOUT && isConnected) {
            lastUpdate = currentTime;
            articleRemoteDataSource.getArticlesByArtists(artists, country, articlesPerArtist, new ArticleRemoteCallbackAdapter(repositoryCallback));
        } else {
            articleLocalDataSource.getArticlesByArtists(artists, userId, new ArticleLocalCallbackAdapter(repositoryCallback));
        }
    }



    public void insertArticles(List<Article> articles, RepositoryCallback repositoryCallback) {
        articleLocalDataSource.insertArticles(articles, new OperationCallback(repositoryCallback));
    }

    public void updateArticle(Article article, RepositoryCallback repositoryCallback) {
        articleLocalDataSource.updateArticle(article, new OperationCallback(repositoryCallback));
    }






    private static class ArticleLocalCallbackAdapter implements ArticleLocalCallback {
        private final RepositoryCallback repositoryCallback;
        private final boolean isFromRemote;

        public ArticleLocalCallbackAdapter(RepositoryCallback repositoryCallback) {
            this.repositoryCallback = repositoryCallback;
            this.isFromRemote = false;
        }

        public ArticleLocalCallbackAdapter(RepositoryCallback repositoryCallback,
                                           boolean isFromRemote) {
            this.repositoryCallback = repositoryCallback;
            this.isFromRemote = isFromRemote;
        }

        @Override
        public void onSuccess(List<Article> articles) {
            Result.ArticleSuccess result = new Result.ArticleSuccess(new ArticleResponse(articles), isFromRemote);
            repositoryCallback.onComplete(result);
        }

        @Override
        public void onFailure(Exception exception) {
            Result.Error resultError = new Result.Error(exception.getMessage());
            repositoryCallback.onComplete(resultError);
        }
    }


    private static class ArticleRemoteCallbackAdapter implements ArticleRemoteCallback {
        private final RepositoryCallback repositoryCallback;
        private final boolean isFromRemote;

        public ArticleRemoteCallbackAdapter(RepositoryCallback repositoryCallback) {
            this.repositoryCallback = repositoryCallback;
            this.isFromRemote = true;
        }

        public ArticleRemoteCallbackAdapter(RepositoryCallback repositoryCallback,
                                            boolean isFromRemote) {
            this.repositoryCallback = repositoryCallback;
            this.isFromRemote = isFromRemote;
        }

        @Override
        public void onSuccess(ArticleResponse articleResponse) {
            Result.ArticleSuccess result = new Result.ArticleSuccess(articleResponse, isFromRemote);
            repositoryCallback.onComplete(result);
        }

        @Override
        public void onFailure(Exception exception) {
            Result.Error resultError = new Result.Error(exception.getMessage());
            repositoryCallback.onComplete(resultError);
        }
    }
}