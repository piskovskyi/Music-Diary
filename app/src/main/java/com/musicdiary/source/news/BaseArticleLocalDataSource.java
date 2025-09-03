package com.musicdiary.source.news;

import com.musicdiary.model.article.Article;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.news.ArticleLocalCallback;

import java.util.List;

public abstract class BaseArticleLocalDataSource {


    public abstract void getArticles(String userId, ArticleLocalCallback articleLocalCallback);

    public abstract void getArticlesByArtists(List<Artist> artists, String userId, ArticleLocalCallback articleLocalCallback);

    public abstract void updateArticle(Article article, BaseOperationCallback operationLocalCallback);

    public abstract void insertArticles(List<Article> articleList, BaseOperationCallback operationLocalCallback);

}
