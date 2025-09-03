package com.musicdiary.ui.list.album;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.musicdiary.model.album.Album;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.repository.album.AlbumRepository;

public class AlbumViewModel extends ViewModel{

    private final AlbumRepository albumRepository;
    private final MutableLiveData<Result> albumAllMutableLiveData;
    private final MutableLiveData<Result> albumInDiaryMutableLiveData;
    private final MutableLiveData<Result> albumOperationsMutableLiveData;

    private final String userId;

    public AlbumViewModel(AlbumRepository albumRepository, String userId) {
        this.albumRepository = albumRepository;
        this.albumAllMutableLiveData = new MutableLiveData<>();
        this.albumInDiaryMutableLiveData = new MutableLiveData<>();
        this.albumOperationsMutableLiveData = new MutableLiveData<>();
        this.userId = userId;
    }


    public MutableLiveData<Result> getAlbumAllMutableLiveData() {
        return albumAllMutableLiveData;
    }

    public MutableLiveData<Result> getAlbumInDiaryMutableLiveData() {
        return albumInDiaryMutableLiveData;
    }

    public MutableLiveData<Result> getAlbumOperationsMutableLiveData() {
        return albumOperationsMutableLiveData;
    }


    public void getAlbumsByArtist(Artist artist, boolean isConnected) {
        albumRepository.getAlbumsByArtist(artist, isConnected, userId, albumAllMutableLiveData::postValue);
    }

    public void getInDiaryAlbumsByArtist(Artist artist) {
        albumRepository.getInDiaryAlbumsByArtist(artist, userId, albumInDiaryMutableLiveData::postValue);
    }

    public void getInDiaryAlbums() {
        albumRepository.getInDiaryAlbums(userId, albumInDiaryMutableLiveData::postValue);
    }


    public void updateAlbum(Album album) { // if artist is null all inDiary albums are returned
        albumRepository.updateAlbum(album, albumOperationsMutableLiveData::postValue);
    }

    public void insertAlbum(Album album) {
        albumRepository.insertAlbum(album, albumOperationsMutableLiveData::postValue);
    }

    public void deleteAlbum(Album album) { // if artist is null all inDiary albums are returned
        albumRepository.deleteAlbum(album, albumOperationsMutableLiveData::postValue);
    }
}
