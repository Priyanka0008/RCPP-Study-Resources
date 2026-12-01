package com.example.rcppstudyresources;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.rcppstudyresources.subject.SubjectAdapter;
import com.example.rcppstudyresources.subject.SubjectModel;
import com.example.rcppstudyresources.subjectfolder.SubjectFolderAdapter;
import com.example.rcppstudyresources.subjectfolder.SubjectFolderModel;

import java.util.ArrayList;
import java.util.List;

public class SubjectFoldersFragment extends Fragment {
    List<SubjectFolderModel> subFolderItems;
    HomeActivity homeActivity;
    RecyclerView rv;
    TextView txtTitle;
    String dept = new String();

    ArrayList<SubjectFolderModel> arrSubjectFolder;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_subject_folders, container, false);
        homeActivity = (HomeActivity) getActivity();

        txtTitle = view.findViewById(R.id.txtSubjectFolderCode);
        txtTitle.setText(homeActivity.subjectCodeSelected);

        rv = view.findViewById(R.id.lstSubjectFolder);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        subFolderItems = new ArrayList<>();
        arrSubjectFolder = new ArrayList<>();
        String sem = homeActivity.semesterSelected;

        arrSubjectFolder = new ArrayList<>();
        arrSubjectFolder.add(new SubjectFolderModel("Syllabus"));
        arrSubjectFolder.add(new SubjectFolderModel("Lab Manual"));
        arrSubjectFolder.add(new SubjectFolderModel("Notes"));
        arrSubjectFolder.add(new SubjectFolderModel("Previous Question Papers"));
        arrSubjectFolder.add(new SubjectFolderModel("Video Lectures"));

        SubjectFolderAdapter subjectAdapter = new SubjectFolderAdapter(requireContext(), arrSubjectFolder);
        rv.setAdapter(subjectAdapter);

        return view;
    }
}