package com.example.rcppstudyresources;

import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

public class HomeFragment extends Fragment {
    CardView cvCO, cvCE, cvME, cvEE;
    String branch = "";
    HomeActivity homeActivity;

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        homeActivity = (HomeActivity) getContext();

        cvCO = view.findViewById(R.id.cvCO);
        cvCO.setOnClickListener(v -> {
//            branch = ((TextView) view.findViewById(R.id.txtBranchCO)).getText().toString();
//            Bundle bundle = new Bundle();
//            bundle.putString("BranchName", branch);
//            getParentFragmentManager().setFragmentResult("DataForSemesterFragment", bundle);
            homeActivity.deptSelected = "CO";
            homeActivity.showSemesterFragment();
        });

        cvCE = view.findViewById(R.id.cvCE);
        cvCE.setOnClickListener(v -> {
//            branch = ((TextView) view.findViewById(R.id.txtBranchCE)).getText().toString();
//            Bundle bundle = new Bundle();
//            bundle.putString("BranchName", branch);
//            getParentFragmentManager().setFragmentResult("DataForSemesterFragment", bundle);
            homeActivity.deptSelected = "CE";
            homeActivity.showSemesterFragment();
        });

        cvME = view.findViewById(R.id.cvME);
        cvME.setOnClickListener(v -> {
//            branch = ((TextView) view.findViewById(R.id.txtBranchME)).getText().toString();
//            Bundle bundle = new Bundle();
//            bundle.putString("BranchName", branch);
//            getParentFragmentManager().setFragmentResult("DataForSemesterFragment", bundle);
            homeActivity.deptSelected = "ME";
            homeActivity.showSemesterFragment();
        });

        cvEE = view.findViewById(R.id.cvEE);
        cvEE.setOnClickListener(v -> {
//            branch = ((TextView) view.findViewById(R.id.txtBranchEE)).getText().toString();
//            Bundle bundle = new Bundle();
//            bundle.putString("BranchName", branch);
//            getParentFragmentManager().setFragmentResult("DataForSemesterFragment", bundle);
            homeActivity.deptSelected = "EE";
            homeActivity.showSemesterFragment();
        });

        return view;
    }
}