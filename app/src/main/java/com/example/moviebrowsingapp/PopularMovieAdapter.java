package com.example.moviebrowsingapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class PopularMovieAdapter extends RecyclerView.Adapter<PopularMovieAdapter.ViewHolder>{
 private List<Movie> movies;
 private Context context;
 private OnMovieClickListener listener;

 public interface OnMovieClickListener{
     void onTrendingClick(Movie movie);

 }

PopularMovieAdapter(Context context,List<Movie> movies,OnMovieClickListener listener){
    this.movies = movies;
    this.context = context;
    this.listener = listener;
}
public void setMovies(List<Movie> movies){
    this.movies = movies;
    notifyDataSetChanged();
}


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_movie_popular, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

    Movie movie = movies.get(position);

    holder.tvTile.setText(movie.getTitle());
    holder.tvRating.setText (String.format("⭐ %.1f",movie.getVoteAverage()));
    holder.itemView.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            if(listener!=null){
                listener.onTrendingClick(movie);
            }
        }
    });
    if(movie.getReleaseDate()!=null && movie.getReleaseDate().length()>=4){
        holder.tvYear.setText(movie.getReleaseDate().substring(0,4));
    }
    else {
        holder.tvYear.setText("N/A");
    }
        if(movie.getPosterPath()!= null){
            Glide.with(context)
                    .load("https://image.tmdb.org/t/p/w500"+movie.getPosterPath())
                    .placeholder(R.drawable.poster_placeholder_bg)
                    .into(holder.ivPoster);
        }
        else{
            holder.ivPoster.setImageResource(R.drawable.poster_placeholder_bg);
        }
    }

    @Override
    public int getItemCount() {

       return movies == null ? 0 : movies.size();
    }
    public Movie getMovieAt(int position){
    return movies.get(position);
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
    ImageView ivPoster;
    TextView tvTile,tvRating,tvYear;

        public ViewHolder(View itemView) {
            super(itemView);
            ivPoster =itemView.findViewById(R.id.ivPoster);
            tvTile = itemView.findViewById(R.id.tvTitle);
            tvYear = itemView.findViewById(R.id.tvYear);
            tvRating = itemView.findViewById(R.id.tvRating);


        }
    }
}
