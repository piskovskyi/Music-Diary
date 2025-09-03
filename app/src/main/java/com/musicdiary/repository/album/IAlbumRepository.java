package com.musicdiary.repository.album;

public interface IAlbumRepository {

    void fetchArticles(String country, int page, long lastUpdate);

    void getFavoriteArticles();



}
