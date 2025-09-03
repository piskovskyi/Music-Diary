package com.musicdiary.ui.article;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.musicdiary.model.article.Article;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.repository.news.ArticleRepository;

public class ArticleViewModel extends ViewModel {

    private final ArticleRepository articleRepository;
    private final int page;
    private final MutableLiveData<Result> articlesMutableLiveData;
    private final MutableLiveData<Result> articleOperationsLiveData;


    public ArticleViewModel(ArticleRepository articleRepository) {
        articlesMutableLiveData = new MutableLiveData<>();
        articleOperationsLiveData = new MutableLiveData<>();
        this.articleRepository = articleRepository;
        this.page = 1;
    }


    public MutableLiveData<Result> getArticleMutableLiveData() {
        return articlesMutableLiveData;
    }

    public MutableLiveData<Result> getArticleOperationsLiveData() {
        return articleOperationsLiveData;
    }


    public void getArticles(String userId, String country, boolean isConnected) {
        articleRepository.fetchArticles(userId, isConnected, country, page, articlesMutableLiveData::postValue);
    }

    public void getArticlesByArtist(String userId, String country, boolean isConnected, Artist artist) {
        articleRepository.fetchArticlesByArtist(userId, country, page, isConnected, artist, articlesMutableLiveData::postValue);
    }


    public void updateArticle(Article article) {
        articleRepository.updateArticle(article, articleOperationsLiveData::postValue);
    }

}
