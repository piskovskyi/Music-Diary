package com.musicdiary.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.musicdiary.model.trend.Trend;

import java.util.List;


@Dao
public interface TrendDao {

    @Query("SELECT * FROM Trend WHERE userId=:userId")
    List<Trend> getAll(String userId);

    @Query("SELECT * FROM Trend WHERE userId=:userId")
    List<Trend> getTrends(String userId);


    @Query("SELECT * FROM Trend WHERE uid = :id")
    Trend getTrend(long id);

    @Insert
    void insertAll(Trend... trends);


    @Insert
    List<Long> insertAllList(List<Trend> trends);

    @Insert
    Long insert(Trend trend);

    @Update
    int updateTrend(Trend trend);

    @Delete
    int delete(Trend trend);

    @Query("DELETE FROM Trend")
    void deleteAll();



}
