package com.example.moviebrowsingapp;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class DetailViewModel extends AndroidViewModel {

   private  MovieDataBase dataBase;
   private final MutableLiveData<Movie> movieLiveData = new MutableLiveData<>();

    public DetailViewModel(@NonNull Application application){
        super(application);
        dataBase = MovieDataBase.getInstance(application);
    }

    public void setMovie(Movie movie){
        movieLiveData.setValue(movie);
    }
    public LiveData<Movie> getMovie(){
        return movieLiveData;
    }
    public void addToWatchList(Movie movie){
        new Thread(( )-> dataBase.movieDao().insert(movie)).start();
    }


}
