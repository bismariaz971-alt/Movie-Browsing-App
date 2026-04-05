package com.example.moviebrowsingapp;

import android.util.Log;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeViewModel  extends ViewModel {

   private MovieRepository repository;

  private   MutableLiveData<List<Movie>> trendingLiveData;
  private   MutableLiveData<List<Movie>> popularLiveData;

    public HomeViewModel(){
        trendingLiveData = new MutableLiveData<>();
        popularLiveData = new MutableLiveData<>();

        repository = new MovieRepository();
         fetchPopularMovies();
         fetchTrendingMovie();



    }

    public LiveData<List<Movie>> getTrendingMovies(){
        return trendingLiveData;
    }

    public LiveData<List<Movie>> getPopularMovies(){
        return popularLiveData;
    }


    private void fetchTrendingMovie(){
        repository.getTrendingMovies().enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if(response.isSuccessful() && response.body()!= null){
                    trendingLiveData.setValue(response.body().getMovies());
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                Log.d("HomeViewModelCall " +"Trending Movies",t.getMessage());
            }
        });
    }
    private void fetchPopularMovies(){
        repository.getPopularMovies().enqueue(new Callback<MovieResponse>() {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if(response.isSuccessful() && response.body()!=null){
                    popularLiveData.setValue(response.body().getMovies());
                }
            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                Log.d("HomeViewModelCall " +" PopularMovies",t.getMessage());
            }
        });
    }



}
