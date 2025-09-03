package com.musicdiary.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.musicdiary.model.article.Article;

import java.util.List;

@Dao
public interface ArticleDao {

    @Query("SELECT * FROM Article WHERE userId = :userId")
    List<Article> getAll(String userId);

    @Query("SELECT * FROM Article WHERE userId = :userId AND uidArtist IN (:artistUids)")
    List<Article> getAll(String userId, List<Long> artistUids);

    @Query("SELECT * FROM article WHERE uid = :id")
    Article getArticle(long id);


    @Insert
    void insertAll(Article... articles);

    @Insert
    List<Long> insertAllList(List<Article> articles);

    @Update
    int updateArticle(Article article);

    @Delete
    void delete(Article article);

    @Query("DELETE FROM Article")
    void deleteAll();



}
