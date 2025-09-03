package com.musicdiary.source.news;

import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.news.ArticleRemoteCallback;

import java.util.List;

public abstract class BaseArticleRemoteDataSource {
    public abstract void getArticlesByArtists(List<Artist> artists, String country, int articlesPerArtist, ArticleRemoteCallback articleRemoteCallback);
    //public abstract void getArticlesByArtist(Artist artist, String country, ArticleRemoteCallback articleRemoteCallback);
}
