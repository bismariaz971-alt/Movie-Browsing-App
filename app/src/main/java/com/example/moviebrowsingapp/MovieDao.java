package com.example.moviebrowsingapp;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface MovieDao {
     @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Movie movie);
    @Delete
    void delete(Movie movie);
   @Query("SELECT * FROM  MovieEntry")
   LiveData<List<Movie>> getAllMovie();

}
