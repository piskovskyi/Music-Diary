package com.musicdiary.ui.list.artist;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.repository.artist.ArtistRepository;

public class ArtistViewModel extends ViewModel {

    private final ArtistRepository artistRepository;
    private final MutableLiveData<Result> artistAllMutableLiveData;
    private final MutableLiveData<Result> artistSearchMutableLiveData;
    private final MutableLiveData<Result> artistOperationsMutableLiveData;
    private String userId;
    private Artist selectedArtist;


    public ArtistViewModel(ArtistRepository artistRepository, String userId) {
        this.artistRepository = artistRepository;
        artistSearchMutableLiveData = new MutableLiveData<>();
        artistAllMutableLiveData = new MutableLiveData<>();
        artistOperationsMutableLiveData = new MutableLiveData<>();
        this.userId = userId;
    }


    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Artist getSelectedArtist() {
        return selectedArtist;
    }

    public void setSelectedArtist(Artist selectedArtist) {
        this.selectedArtist = selectedArtist;
        
    }

    public MutableLiveData<Result> getArtistSearchMutableLiveData() {
        return artistSearchMutableLiveData;
    }

    public MutableLiveData<Result> getArtistAllMutableLiveData() {
        return artistAllMutableLiveData;
    }

    public MutableLiveData<Result> getArtistOperationsMutableLiveData() {
        return artistOperationsMutableLiveData;
    }



    public void searchArtists(String name, boolean isConnected) {
        artistRepository.searchArtist(name, isConnected, userId, artistSearchMutableLiveData::postValue);
    }

    public void getAllArtists(String name) {
        artistRepository.getArtists(name, userId, artistAllMutableLiveData::postValue);
    }


    public void updateArtist(Artist artist) {
        artistRepository.updateArtist(artist, artistOperationsMutableLiveData::postValue);
    }

    public void insertArtist(Artist artist) {
        artistRepository.insertArtist(artist, artistOperationsMutableLiveData::postValue);
    }

    public void deleteArtist(Artist artist) {
        artistRepository.deleteArtist(artist, artistOperationsMutableLiveData::postValue);
    }

}
