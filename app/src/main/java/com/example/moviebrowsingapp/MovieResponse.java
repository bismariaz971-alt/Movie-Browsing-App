package com.example.moviebrowsingapp;

import com.google.gson.annotations.SerializedName;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public class MovieResponse {
    @SerializedName("results")
   private  List<Movie> movies;

    public List<Movie> getMovies(){
        return  movies;
    }
}
