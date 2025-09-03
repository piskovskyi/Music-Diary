package com.musicdiary.service;

import com.musicdiary.model.article.ArticleResponse;
import com.musicdiary.utils.Constants;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

public interface NewsAPIService {

    @GET(Constants.NEWS_API_URL +
            Constants.TOP_HEADLINES_ENDPOINT
    )
    Call<ArticleResponse> getArticles(
            @Query(Constants.TOP_HEADLINES_COUNTRY_PARAM) String country,
            @Query(Constants.TOP_HEADLINES_PAGE_SIZE_PARAM) int pageSize,
            @Header("Authorization") String apiKey);


    @GET(Constants.NEWS_API_URL +
            Constants.EVERYTHING_ENDPOINT
    )
    Call<ArticleResponse> getArticlesQuery(
            @Query(Constants.QUERY_PARAM) String query,
            @Query(Constants.TOP_HEADLINES_PAGE_SIZE_PARAM) int pageSize,
            @Header("Authorization") String apiKey);

}
