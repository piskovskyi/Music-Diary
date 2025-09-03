package com.musicdiary.ui.list.artist;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.musicdiary.repository.artist.ArtistRepository;


public class ArtistViewModelFactory implements ViewModelProvider.Factory {

    private final ArtistRepository artistRepository;
    private final String userId;

    public ArtistViewModelFactory(ArtistRepository artistRepository, String userId) {
        this.artistRepository = artistRepository;
        this.userId = userId;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        return (T) new ArtistViewModel(artistRepository, userId);
    }
}