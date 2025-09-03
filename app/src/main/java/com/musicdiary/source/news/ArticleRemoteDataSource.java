package com.musicdiary.source.news;

import androidx.annotation.NonNull;
import com.musicdiary.model.article.Article;
import com.musicdiary.model.article.ArticleResponse;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.news.ArticleRemoteCallback;
import com.musicdiary.service.NewsAPIService;
import com.musicdiary.service.ServiceLocator;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ArticleRemoteDataSource extends BaseArticleRemoteDataSource {
    private final NewsAPIService articleAPIService;
    private final String apiKey;

    public ArticleRemoteDataSource(String apiKey) {
        this.apiKey = apiKey;
        this.articleAPIService = ServiceLocator.getInstance().getNewsAPIService();
    }

    @Override
    public void getArticlesByArtists(List<Artist> artists, String country, int articlesPerArtist, ArticleRemoteCallback articleRemoteCallback) {
        if (artists == null || artists.isEmpty()) {
            articleRemoteCallback.onFailure(new Exception("No artist in the Diary."));
            return;
        }

        List<Article> articles = new ArrayList<>();
        AtomicInteger countCalls = new AtomicInteger(0); // Necessary to count results from asynchronous calls
        AtomicInteger countSuccess = new AtomicInteger(0); // Necessary to count results from asynchronous calls


        for (Artist artist : artists) {
            Call<ArticleResponse> newsResponseCall = articleAPIService.getArticlesQuery(
                    artist.getName(), articlesPerArtist, apiKey);

            newsResponseCall.enqueue(new Callback<ArticleResponse>() {
                @Override
                public void onResponse(@NonNull Call<ArticleResponse> call,
                                       @NonNull Response<ArticleResponse> response) {

                    if (response.body() != null && response.isSuccessful() &&
                            !response.body().getStatus().equals("error")) {

                        countSuccess.incrementAndGet();
                        for (Article article : response.body().getArticles()) {
                            article.setUidArtist(artist.getUid());
                            article.setArtistName(artist.getName());
                            articles.add(article);
                        }

                        checkCompleted();
                    }
                }

                @Override
                public void onFailure(@NonNull Call<ArticleResponse> call, @NonNull Throwable t) {
                    checkCompleted();
                }


                private void checkCompleted() {
                    if (countCalls.incrementAndGet() == artists.size()) {
                        if (countSuccess.get() == 0) {
                            articleRemoteCallback.onFailure(new Exception("All requests failed."));
                        }
                        else {
                            ArticleResponse result = new ArticleResponse();
                            result.setStatus("ok");
                            result.setArticles(articles);

                            articleRemoteCallback.onSuccess(result);
                        }
                    }
                }
            });
        }
    }
}
