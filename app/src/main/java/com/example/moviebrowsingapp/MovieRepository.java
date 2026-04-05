package com.example.moviebrowsingapp;

import retrofit2.Call;

public class MovieRepository {
    private static final String API_KEY = "0585dd37514e221f5553d1364d23617a";

    public MovieRepository(){

    }


    public Call<MovieResponse> getTrendingMovies(){
        return RetrofitInstance.getApiService().getTrendingMovies(API_KEY);
    }
    public Call<MovieResponse> getPopularMovies(){
        return RetrofitInstance.getApiService().getPopularMovies(API_KEY);
    }
    public Call<MovieResponse> searchMovie(String movie){
        return RetrofitInstance.getApiService().searchMovies(API_KEY,movie);
    }


}
