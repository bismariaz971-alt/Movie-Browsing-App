package com.example.moviebrowsingapp;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitInstance {

    private static final String BASE_URL = "https://api.themoviedb.org/3/";

    private static  ApiService apiService;

 private RetrofitInstance(){

 }
 public static ApiService getApiService(){
     if(apiService == null ){
         Retrofit retrofit = new Retrofit.Builder()
                 .baseUrl(BASE_URL)
                 .addConverterFactory(GsonConverterFactory.create())
                 .build();

         apiService = retrofit.create(ApiService.class);
     }
     return apiService;
 }

}


//0585dd37514e221f5553d1364d23617a
