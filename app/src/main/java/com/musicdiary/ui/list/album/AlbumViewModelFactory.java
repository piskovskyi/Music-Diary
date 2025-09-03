package com.musicdiary.ui.list.album;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.musicdiary.repository.album.AlbumRepository;


public class AlbumViewModelFactory implements ViewModelProvider.Factory {

    private final AlbumRepository albumRepository;
    private final String userId;

    public AlbumViewModelFactory(AlbumRepository albumRepository, String userId) {
        this.albumRepository = albumRepository;
        this.userId = userId;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        return (T) new AlbumViewModel(albumRepository, userId);
    }
}