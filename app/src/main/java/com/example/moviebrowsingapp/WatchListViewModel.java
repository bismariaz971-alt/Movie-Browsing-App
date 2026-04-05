package com.example.moviebrowsingapp;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class WatchListViewModel extends AndroidViewModel {
    private MovieDataBase dataBase;
   private LiveData<List<Movie>> allMovies;

    public WatchListViewModel(@NonNull Application application){
        super(application);
        dataBase =  MovieDataBase.getInstance(application);

        allMovies = dataBase.movieDao().getAllMovie();
    }
    public LiveData<List<Movie>>  getAllMovies(){
        return allMovies;
    }

    public void insertMovie(Movie movie){
        new Thread(()-> dataBase.movieDao().insert(movie)).start();
    }
    public void deleteMovie(Movie movie){
        new Thread(()-> dataBase.movieDao().delete(movie)).start();
    }



}
