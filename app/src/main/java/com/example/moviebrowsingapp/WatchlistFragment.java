package com.example.moviebrowsingapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.ArrayList;


public class WatchlistFragment extends Fragment {
private WatchListViewModel watchListViewModel;
private RecyclerView rvWatchlist;
private TextView tvEmptyState;
private PopularMovieAdapter adapter;


    public WatchlistFragment() {
        // Required empty public constructor
    }






    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
     View view = inflater.inflate(R.layout.fragment_watchlist,container,false);
     return view;

    }
    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);

        //viewModle setup

       watchListViewModel = new ViewModelProvider(this).get(WatchListViewModel.class);
       adapter = new PopularMovieAdapter(requireContext(),new ArrayList<>(),movie -> {
           if(NavHostFragment.findNavController(this).getCurrentDestination().getId()
                   == R.id.watchList) {
               Bundle bundle = new Bundle();
               bundle.putParcelable("movie",movie);

               NavHostFragment.findNavController(this)
                       .navigate(R.id.action_home_to_detail,bundle);
           }

       });
       tvEmptyState = view.findViewById(R.id.tvEmptyState);
       //set up recyclerView
       rvWatchlist = view.findViewById(R.id.rvWatchlist);
       rvWatchlist.setLayoutManager(new LinearLayoutManager(requireContext()));
       rvWatchlist.setAdapter(adapter);

       watchListViewModel.getAllMovies().observe(getViewLifecycleOwner(),movies -> {
           adapter.setMovies(movies);
           if(movies == null|| movies.isEmpty() ){
               tvEmptyState.setVisibility(View.VISIBLE);
           }
           else{
               tvEmptyState.setVisibility(View.GONE);
           }
       });
        ItemTouchHelper.SimpleCallback simpleCallback = new ItemTouchHelper.SimpleCallback(0,ItemTouchHelper.RIGHT | ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
             return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
             int position = viewHolder.getAdapterPosition();
             Movie movie = adapter.getMovieAt(position);
             watchListViewModel.deleteMovie(movie);
            }
        };
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(simpleCallback);
        itemTouchHelper.attachToRecyclerView(rvWatchlist);





    }


}
