package com.example.rcppstudyresources;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentResultListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.rcppstudyresources.semester.SemesterAdapter;
import com.example.rcppstudyresources.semester.SemesterModel;

import java.util.ArrayList;

public class SemesterFragment extends Fragment {
    RecyclerView rv;
    ArrayList<SemesterModel> arrSemester;
    String temp;

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_semester, container, false);

        rv = view.findViewById(R.id.lstSemester);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        arrSemester = new ArrayList<>();
        arrSemester.add(new SemesterModel("Semester I"));
        arrSemester.add(new SemesterModel("Semester II"));
        arrSemester.add(new SemesterModel("Semester III"));
        arrSemester.add(new SemesterModel("Semester IV"));
        arrSemester.add(new SemesterModel("Semester V"));
        arrSemester.add(new SemesterModel("Semester VI"));

        SemesterAdapter semesterAdapter = new SemesterAdapter(requireContext(), arrSemester);
        rv.setAdapter(semesterAdapter);

        return view;
    }
}