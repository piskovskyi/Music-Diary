package com.musicdiary.repository.artist;

public interface IArtistRepository {

    void fetchArticles(String country, int page, long lastUpdate);

    void getFavoriteArticles();



}
