package com.example.moviebrowsingapp;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import java.util.ArrayList;


public class SearchFragment extends Fragment {
private SearchViewModel searchViewModel ;
private RecyclerView rvSearchResults;

private PopularMovieAdapter popularAdapter;

private EditText etSearch;
private TextView tvEmptySpace;

    public SearchFragment() {

    }





    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_seach,container,false);
        return view;
    }
    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);
       // setVeiwModel
        searchViewModel = new ViewModelProvider(this).get(SearchViewModel.class);
        // find ids
        rvSearchResults = view.findViewById(R.id.rvSearchResults);
        etSearch = view.findViewById(R.id.etSearch);
        tvEmptySpace = view.findViewById(R.id.tvEmptyState);
        // Setup RecyclerView
        popularAdapter = new PopularMovieAdapter(requireContext(),new ArrayList<>(),movie -> {
            if(NavHostFragment.findNavController(this).getCurrentDestination().getId()
                    == R.id.search) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("movie",movie);

                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_home_to_detail,bundle);
            }

        });
        rvSearchResults.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvSearchResults.setAdapter(popularAdapter);

        searchViewModel.getSearchMovies().observe(getViewLifecycleOwner(),movies -> {
            if(movies!= null ){
                popularAdapter.setMovies(movies);
                rvSearchResults.setVisibility(View.VISIBLE);
                tvEmptySpace.setVisibility(View.GONE);
            }
            else{
                popularAdapter.setMovies(new ArrayList<>());
                rvSearchResults.setVisibility(View.GONE);
                tvEmptySpace.setVisibility(View.VISIBLE);
            }

        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {


            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().trim();
                if (!query.isEmpty() && query.length()>=3) {
                    searchViewModel.searchMovies(query);
                    tvEmptySpace.setVisibility(View.GONE);
                    rvSearchResults.setVisibility(View.VISIBLE);

                } else {

                    popularAdapter.setMovies(new ArrayList<>());
                    rvSearchResults.setVisibility(View.GONE);
                    tvEmptySpace.setVisibility(View.VISIBLE);
                }
            }
        });






    }

}