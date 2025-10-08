package com.example.ejemplorecyclerviewv1;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;


public class DescripcionFragment extends Fragment {

    private Animales animal;

    public DescripcionFragment(Animales animal) {
        this.animal = animal;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_descripcion, container, false);

                ImageView fotoAnimal = view.findViewById(R.id.imagenAnimal);

        TextView descripcionAnimal = view.findViewById(R.id.descripcionAnimal);
        Button volver = view.findViewById(R.id.volver);

        Picasso.get().load(animal.getUrlImagen()).into(fotoAnimal);
        descripcionAnimal.setText(animal.getDescripcion());

        volver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fm = getActivity().getSupportFragmentManager();
                FragmentTransaction ft = fm.beginTransaction();
                Fragment f = new RecyclerViewFragment();
                ft.replace(R.id.main, f);
                ft.commit();
            }
        });
        return view;
    }
}