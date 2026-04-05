package com.example.moviebrowsingapp;

import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;




public class DetailFragment extends Fragment {
    private ImageView ivBackDrop, ivPoster;
    private TextView tvTitle, tvOverView, tvRating, tvYear;
    private LinearLayout layoutGenres;
    private Button btnAddToWatchlist;
  private DetailViewModel viewModel;


    public DetailFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_detail, container, false);
        return view;

    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ivBackDrop = view.findViewById(R.id.ivBackdrop);
        ivPoster = view.findViewById(R.id.ivPoster);
        tvTitle = view.findViewById(R.id.tvTitle);
        tvRating = view.findViewById(R.id.tvRating);
        tvYear = view.findViewById(R.id.tvYear);
        tvOverView = view.findViewById(R.id.tvOverview);
        layoutGenres = view.findViewById(R.id.layoutGenres);
        btnAddToWatchlist = view.findViewById(R.id.btnAddToWatchlist);

        viewModel = new ViewModelProvider(this).get(DetailViewModel.class);

        if(getArguments()!= null){
            Movie movie = getArguments().getParcelable("movie");
            viewModel.setMovie(movie);
        }
        viewModel.getMovie().observe(getViewLifecycleOwner(),movie -> {
            if(movie == null)
                return;
            tvTitle.setText(movie.getTitle());
            tvRating.setText("⭐ "+movie.getVoteAverage());
            tvOverView.setText(movie.getOverview());
            if(movie.getReleaseDate()!=null && movie.getReleaseDate().length()>=4){
                tvYear.setText(movie.getReleaseDate().substring(0,4));
            }
            Glide.with(requireContext())
                    .load("https://image.tmdb.org/t/p/w500"+movie.getPosterPath())
                    .into(ivPoster);
            Glide.with(requireContext())
                    .load("https://image.tmdb.org/t/p/w1280"+movie.getBackdropPath())
                    .into(ivBackDrop);
            layoutGenres.removeAllViews();
           if(movie.getGenreIds() != null){
               for(Integer genreId : movie.getGenreIds()){
                   TextView chip = new TextView(requireContext());
                   chip.setText(getGenreName(genreId));
                   chip.setTextColor(Color.WHITE);
                   chip.setBackgroundResource(R.drawable.search_bg);
                   chip.setPadding(30, 15, 30, 15);
                   LinearLayout.LayoutParams params =
                           new LinearLayout.LayoutParams(
                                   LinearLayout.LayoutParams.WRAP_CONTENT,
                                   LinearLayout.LayoutParams.WRAP_CONTENT
                           );

                   params.setMargins(15, 15, 15, 15);
                   chip.setLayoutParams(params);

                   layoutGenres.addView(chip);
               }
           }



        });
        btnAddToWatchlist.setOnClickListener(v -> {
            Movie movie = viewModel.getMovie().getValue();
            if (movie != null) {
                viewModel.addToWatchList(movie);
                Toast.makeText(requireContext(),
                        "Added to Watchlist!", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private String getGenreName(int id) {
        switch (id) {
            case 28: return "Action";
            case 12: return "Adventure";
            case 16: return "Animation";
            case 35: return "Comedy";
            case 18: return "Drama";
            case 27: return "Horror";
            case 878: return "Sci-Fi";
            case 10749: return "Romance";
            default: return "Genre";
        }


        

    }
}
