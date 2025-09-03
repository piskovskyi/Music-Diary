package com.musicdiary.repository.news;

import com.musicdiary.model.article.ArticleResponse;

public interface ArticleRemoteCallback {

    void onSuccess(ArticleResponse articleResponse);
    void onFailure(Exception exception);

}



