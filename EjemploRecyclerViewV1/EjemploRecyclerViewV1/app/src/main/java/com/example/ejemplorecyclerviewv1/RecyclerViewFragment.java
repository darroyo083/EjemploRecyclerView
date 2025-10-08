package com.example.ejemplorecyclerviewv1;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

public class RecyclerViewFragment extends Fragment implements MyRecyclerViewAdapter.ItemClickListener  {
    MyRecyclerViewAdapter adapter;

    private ArrayList<Animales> animalNames;

    public RecyclerViewFragment() {
        // Required empty public constructor
    }

        @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recycler_view, container, false);
        // data to populate the RecyclerView with
        animalNames = new ArrayList<>();
        animalNames.add(new Animales("Horse", "Esto es un caballo","https://i.imgur.com/YsCih4V.png"));
        animalNames.add(new Animales("Cow", "Esto es una vaca","https://i.imgur.com/YsCih4V.png"));
        animalNames.add(new Animales("Camel","Esto es un camello","https://i.imgur.com/YsCih4V.png"));
        animalNames.add(new Animales("Sheep","Esto es una oveja","https://i.imgur.com/YsCih4V.png"));
        animalNames.add(new Animales("Goat","Esto es una cabra","https://i.imgur.com/YsCih4V.png"));

        // set up the RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.rvAnimals);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new MyRecyclerViewAdapter(getContext(), animalNames);
        adapter.setClickListener(this);
        recyclerView.setAdapter(adapter);

        return view;
    }
    @Override
    public void onItemClick(View view, int position) {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        Fragment df = new DescripcionFragment(animalNames.get(position));

        ft.replace(R.id.main, df);
        ft.commit();

    }
}