package com.musicdiary.ui.article;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.musicdiary.repository.news.ArticleRepository;


public class ArticleViewModelFactory implements ViewModelProvider.Factory {

    private final ArticleRepository articleRepository;

    public ArticleViewModelFactory(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        return (T) new ArticleViewModel(articleRepository);
    }
}