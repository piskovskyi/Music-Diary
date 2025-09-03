package com.musicdiary.ui.list.trend;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.musicdiary.repository.trend.TrendRepository;


public class TrendViewModelFactory implements ViewModelProvider.Factory {

    private final TrendRepository trendRepository;
    private final String userId;

    public TrendViewModelFactory(TrendRepository trendRepository, String userId) {
        this.trendRepository = trendRepository;
        this.userId = userId;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        return (T) new TrendViewModel(trendRepository, userId);
    }
}