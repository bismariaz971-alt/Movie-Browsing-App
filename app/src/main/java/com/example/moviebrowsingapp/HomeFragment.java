package com.example.moviebrowsingapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import java.util.ArrayList;


public class HomeFragment extends Fragment  {


   private HomeViewModel homeViewModel ;

   private RecyclerView rvTrending,rvPopular;
    private TrendingMoviesAdapter trendingAdapter;
    private PopularMovieAdapter popularAdapter;
    private EditText etSearch;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_home,container,false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);

        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        // recyclerViews
        rvPopular = view.findViewById(R.id.rvPopular);
        rvTrending = view.findViewById(R.id.rvTrending);
        etSearch = view.findViewById(R.id.etSearch);

        etSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavHostFragment.findNavController(HomeFragment.this)
                        .navigate(R.id.search);
            }
        });

        //adapters
        trendingAdapter = new TrendingMoviesAdapter(requireContext(),new ArrayList<>(),movie -> {
            if(NavHostFragment.findNavController(this).getCurrentDestination().getId()
                    == R.id.home) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("movie",movie);

                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_home_to_detail,bundle);
            }

        });
        popularAdapter = new PopularMovieAdapter(requireContext(),new ArrayList<>(),movie -> {
            if(NavHostFragment.findNavController(this).getCurrentDestination().getId()
                    == R.id.home) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("movie",movie);

                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_home_to_detail,bundle);
            }

            });


        // set Adapter
        rvTrending.setLayoutManager(new LinearLayoutManager(requireContext(),LinearLayoutManager.HORIZONTAL,false));
        rvTrending.setAdapter(trendingAdapter);

        rvPopular.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvPopular.setAdapter(popularAdapter);

        homeViewModel.getTrendingMovies().observe(getViewLifecycleOwner(),movies -> {
         trendingAdapter.setMovies(movies);
        });
        homeViewModel.getPopularMovies().observe(getViewLifecycleOwner(),movies -> {
            popularAdapter.setMovies(movies);
        });






    }





}