package com.example.mapaarbol;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

public class familiafragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.familiafragment, container, false);

        CardView cardPadre = view.findViewById(R.id.cardPadre);
        CardView cardMadre = view.findViewById(R.id.cardMadre);

        cardPadre.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentcontainer, new padrefragment())
                    .addToBackStack(null)
                    .commit();
        });

        cardMadre.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentcontainer, new madrefragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }

}