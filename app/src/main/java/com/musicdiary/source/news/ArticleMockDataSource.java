package com.musicdiary.source.news;

import static com.musicdiary.utils.Constants.API_KEY_ERROR;

import android.util.Log;

import com.musicdiary.model.article.ArticleResponse;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.repository.news.ArticleRemoteCallback;
import com.musicdiary.utils.Constants;
import com.musicdiary.utils.JSONParseUtil;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class ArticleMockDataSource extends BaseArticleRemoteDataSource {
    private final JSONParseUtil jsonParseUtil;

    public ArticleMockDataSource(JSONParseUtil jsonParserUtil) {
        this.jsonParseUtil = jsonParserUtil;
    }

    @Override
    public void getArticlesByArtists(List<Artist> artists, String country, int articlesPerArtist, ArticleRemoteCallback articleRemoteCallback) {
        ArticleResponse articleResponse = null;

        try {
            articleResponse = jsonParseUtil.parseJSONFile(Constants.SAMPLE_JSON_FILENAME);
        } catch (IOException e) {
            Log.d("e", Objects.requireNonNull(e.getMessage()));
        }

        if (articleResponse != null) {
            articleRemoteCallback.onSuccess(articleResponse);
        } else {
            articleRemoteCallback.onFailure(new Exception(API_KEY_ERROR));
        }
    }

}
