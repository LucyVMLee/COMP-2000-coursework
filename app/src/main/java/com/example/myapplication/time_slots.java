package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Toast;


public class time_slots extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private Button btn9am, btn11am, btn1pm, btn3pm, custombtn;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_time_slots, container, false);
        Toast.makeText(getActivity(), "fragment", Toast.LENGTH_LONG).show();


        btn9am = view.findViewById(R.id.btn9am);
        btn9am.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(requireContext(), manager_choose_e_or_m.class);
                startActivity(intent);
            }
        });
        btn11am = view.findViewById(R.id.btn11am);
        btn11am.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(requireContext(), manager_choose_e_or_m.class);
                startActivity(intent);
            }
        });
        btn1pm = view.findViewById(R.id.btn1pm);
        btn1pm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(requireContext(), manager_choose_e_or_m.class);
                startActivity(intent);
            }
        });
        btn3pm = view.findViewById(R.id.btn3pm);
        btn3pm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(requireContext(), manager_choose_e_or_m.class);
                startActivity(intent);
            }
        });
        custombtn = view.findViewById(R.id.custom);
        custombtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(requireContext(), manager_choose_e_or_m.class);
                startActivity(intent);
            }
        });



        return view;

    }

}