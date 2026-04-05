package com.example.moviebrowsingapp;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SearchViewModel extends ViewModel {
    private MovieRepository repository;
    private MutableLiveData<List<Movie>> searchResultsLiveData;


    public SearchViewModel(){
        searchResultsLiveData = new MutableLiveData<>();
        repository = new MovieRepository();
    }

    public LiveData<List<Movie>> getSearchMovies(){
        return searchResultsLiveData;
    }

    public void searchMovies(String query){
        Call<MovieResponse> call = repository.searchMovie(query);
        Log.d("SearchVM", "URL: " + call.request().url());
        call.enqueue(new Callback<MovieResponse>()
         {
            @Override
            public void onResponse(Call<MovieResponse> call, Response<MovieResponse> response) {
                if(response.isSuccessful() && response.body()!=null){
                 searchResultsLiveData.setValue(response.body().getMovies());
                    Log.d("SearchVM", "Results: " + response.body().getMovies().size());
                    searchResultsLiveData.setValue(response.body().getMovies());
                }
                else {
                    Log.d("SearchVM", "Response failed: " + response.code());
                }

            }

            @Override
            public void onFailure(Call<MovieResponse> call, Throwable t) {
                Log.d("SearchViewModelCall " +"Error",t.getMessage());
            }
        });
    }
}
