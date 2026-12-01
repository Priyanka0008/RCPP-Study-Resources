package com.example.rcppstudyresources;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.rcppstudyresources.subjectdata.SubjectDataAdapter;
import com.example.rcppstudyresources.subjectdata.SubjectDataModel;
import com.example.rcppstudyresources.subjectfolder.SubjectFolderAdapter;
import com.example.rcppstudyresources.subjectfolder.SubjectFolderModel;

import java.util.ArrayList;
import java.util.List;

public class SubjectDataFragment extends Fragment {
    List<SubjectDataModel> subDataItems;
    HomeActivity homeActivity;
    RecyclerView rv;
    TextView txtTitle;
    String dept = new String();
    String[] subData;

    ArrayList<SubjectDataModel> arrSubjectData;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_subject_data, container, false);
        homeActivity = (HomeActivity) getActivity();

        txtTitle = view.findViewById(R.id.txtSubjectDataCode);
        txtTitle.setText(homeActivity.subjectCodeSelected);

        rv = view.findViewById(R.id.lstSubjectData);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        arrSubjectData = new ArrayList<>();

        arrSubjectData = new ArrayList<>();

        switch (homeActivity.deptSelected) {
            case "CO":
                switch (homeActivity.semesterSelected) {
                    case "Semester I":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22001":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("ICT_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("ICT_Manual"));
                                        break;
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22002":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("WPC_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("WPC_Manual"));
                                        break;
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22003":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("EGM_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("EGM_Manual"));
                                        break;
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22101":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("ENG_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("ENG_Manual"));
                                        break;
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22102":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("BSC_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("BSC_Manual"));
                                        break;
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22103":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("BMA_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("BMA_Manual"));
                                        break;
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                        }
                        break;
                    case "Semester II":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22009":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("BCC_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22013":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("CPH_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("CPH_Manual"));
                                    case "Notes":
                                        arrSubjectData.add(new SubjectDataModel("Unit 1_Features of Computer Hardware"));
                                        arrSubjectData.add(new SubjectDataModel("Unit 2_Motherboard"));
                                        arrSubjectData.add(new SubjectDataModel("Unit 3_Processor"));
                                        arrSubjectData.add(new SubjectDataModel("Unit 4_Hard Disk"));
                                        arrSubjectData.add(new SubjectDataModel("Central Processing Unit"));
                                        arrSubjectData.add(new SubjectDataModel("Processor"));
                                        break;
                                    case "Previous Question Paper":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22014":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("WPD_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22215":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("EEC_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("EEC_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22224":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("AMA_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22225":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("BEC_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("BEC_Manual"));
                                        break;
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22226":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("PCI_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("PCI_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                        }
                        break;

                    case "Semester III":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22316":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("OOP_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("OOP_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22317":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("DSU_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("DSU_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22318":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("CGR_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("CGR_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22319":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("DMS_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("DMS_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22320":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("DTE_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("DTE_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                        }
                        break;

                    case "Semester IV":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22034":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("GAD_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("GAD_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22412":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("JPR_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("JPR_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22413":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("SEM_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22414":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("DCC_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22415":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("MIC_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("MIC_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                        }
                        break;

                    case "Semester V":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22058":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("CPP_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22447":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("EST_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22516":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("OSY_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("OSY_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22517":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("AJP_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("AJP_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22518":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("STE_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("STE_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22519":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("CSS_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                        }
                        break;

                    case "Semester VI":
                        switch (homeActivity.subjectCodeSelected) {
                            case "22032":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("EDE_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22060":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("CPE_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22509":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("MAN_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22616":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("PWP_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("PWP_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22617":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("MAD_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("MAD_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22618":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("ETI_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("ETI_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                            case "22619":
                                switch (homeActivity.subjectFolderSelected) {
                                    case "Syllabus":
                                        arrSubjectData.add(new SubjectDataModel("WBP_Syllabus"));
                                        break;
                                    case "Lab Manual":
                                        arrSubjectData.add(new SubjectDataModel("WBP_Manual"));
                                    case "Notes":
                                    case "Previous Question Papers":
                                    case "Video Lectures":
                                        arrSubjectData.add(new SubjectDataModel("Coming Soon ..."));
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;

            case "CE":
                break;

            case "ME":
                break;

            case "EE":
                break;
        }

        SubjectDataAdapter subjectDataAdapter = new SubjectDataAdapter(requireContext(), arrSubjectData);
        rv.setAdapter(subjectDataAdapter);

        return view;
    }
}