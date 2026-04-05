package com.example.moviebrowsingapp;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @GET("trending/movie/week")
    Call<MovieResponse> getTrendingMovies(@Query("api_key") String apiKey);
    @GET("movie/popular")
    Call<MovieResponse> getPopularMovies(@Query("api_key") String apiKey);
   @GET("search/movie")  // Defines GET request for searching movies
    Call<MovieResponse> searchMovies(
            @Query("api_key") String apiKey,
            @Query("query")  String searchQuery);



}
