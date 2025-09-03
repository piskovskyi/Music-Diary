package com.musicdiary.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.musicdiary.model.user.User;

import java.util.List;

@Dao
public interface UserDao {

    @Query("SELECT * FROM user")
    List<User> getAll();

    @Query("SELECT * FROM user WHERE idToken = :idToken")
    User getUser(String idToken);

    @Query("SELECT * FROM user WHERE email = :email")
    User getUserByEmail(String email);

    @Insert
    void insert(User user);

    @Insert
    void insertAllList(List<User> users);


    @Update
    int updateUser(User user);

    @Delete
    void delete(User user);

    @Query("DELETE FROM User")
    void deleteAll();



}
