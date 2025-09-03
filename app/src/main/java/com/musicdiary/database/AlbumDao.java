package com.musicdiary.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.musicdiary.model.album.Album;

import java.util.List;

@Dao
public interface AlbumDao {

    @Query("SELECT * FROM Album WHERE userId=:userId")
    List<Album> getAll(String userId);

    @Query("SELECT * FROM Album WHERE uidArtist LIKE :uidArtist AND userId=:userId")
    List<Album> getAlbumsByArtist(String uidArtist, String userId);


    @Query("SELECT * FROM Album WHERE userId=:userId AND inDiary=1")
    List<Album> getAlbumsInDiary(String userId);

    @Query("SELECT * FROM Album WHERE uidArtist LIKE :uidArtist AND userId=:userId AND inDiary=1")
    List<Album> getAlbumsInDiaryByArtist(String uidArtist, String userId);

    @Query("SELECT * FROM Album WHERE uid = :id")
    Album getAlbum(long id);

    @Insert
    List<Long> insertAllList(List<Album> albums);

    @Insert
    Long insert(Album album);

    @Update
    int updateAlbum(Album album);

    @Delete
    int delete(Album album);

    @Query("DELETE FROM Album")
    void deleteAll();



}
