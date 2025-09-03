package com.musicdiary.repository.news;

import com.musicdiary.model.article.Article;
import java.util.List;

public interface ArticleLocalCallback {

    void onSuccess(List<Article> articles);
    void onFailure(Exception exception);

}



