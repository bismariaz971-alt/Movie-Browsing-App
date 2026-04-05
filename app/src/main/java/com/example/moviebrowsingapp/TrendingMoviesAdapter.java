package com.example.moviebrowsingapp;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class TrendingMoviesAdapter extends RecyclerView.Adapter<TrendingMoviesAdapter.ViewHodler> {
    private Context context;
   private List<Movie> movies;
   private OnMovieClickListener listener;

   public  interface  OnMovieClickListener{
       void onMovieClick(Movie movie);
   }

    public void setMovies(List<Movie> movies){
        this.movies = movies;
        notifyDataSetChanged();
    }

    public TrendingMoviesAdapter(Context context,List<Movie> movies,OnMovieClickListener listener){
        this.movies = movies;
        this.context = context;
        this.listener = listener;

    }
    @NonNull
    @Override
    public ViewHodler onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
       View view = LayoutInflater.from(context).inflate(R.layout.item_movie_trending,parent,false);
        return new ViewHodler(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrendingMoviesAdapter.ViewHodler holder, int position) {
        Movie movie = movies.get(position);
        holder.tvTitle.setText(movie.getTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(listener!=null){
                    listener.onMovieClick(movie);
                }
            }
        });
        holder.tvRating.setText(String.format("⭐ %.1f",movie.getVoteAverage()));
        if(movie.getPosterPath()!=null){
            Glide.with(context)
                    .load("https://image.tmdb.org/t/p/w500"+movie.getPosterPath())
                    .placeholder(R.drawable.poster_placeholder_bg)
                    .into(holder.ivPoster);
        }

    }

    @Override
    public int getItemCount()
    {
        return movies.size();
    }

    public  static class   ViewHodler extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvTitle,tvRating;

        public ViewHodler(@NonNull View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.ivPoster);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvRating = itemView.findViewById(R.id.tvRating);
        }
    }
}
