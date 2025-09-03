package com.musicdiary.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.musicdiary.model.artist.Artist;

import java.util.List;

@Dao
public interface ArtistDao {

    @Query("SELECT * FROM Artist WHERE userId=:userId")
    List<Artist> getAll(String userId);

    @Query("SELECT * FROM Artist WHERE name LIKE :name AND userId=:userId")
    List<Artist> getArtistsByName(String name, String userId);

    @Query("SELECT * FROM Artist WHERE uid = :id")
    Artist getArtist(long id);

    @Insert
    void insertAll(Artist... artists);

    @Insert
    List<Long> insertAllList(List<Artist> artists);

    @Insert
    Long insert(Artist artist);

    @Update
    int updateArtist(Artist artist);

    @Delete
    int delete(Artist artist);

    @Query("DELETE FROM Artist")
    void deleteAll();



}
