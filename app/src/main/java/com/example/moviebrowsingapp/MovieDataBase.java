package com.example.moviebrowsingapp;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;



@Database(entities = {Movie.class},version = 1)
public  abstract class MovieDataBase  extends RoomDatabase {

    public  abstract MovieDao movieDao();

    private static MovieDataBase instance;

    public static synchronized MovieDataBase getInstance(Context context){
        if(instance == null){
            instance = Room.databaseBuilder
                    (context.getApplicationContext(),
                            MovieDataBase.class,"MovieDataBase")
                    .allowMainThreadQueries()
                    .build();

        }
        return instance;

    }
}
