package com.example.rcppstudyresources;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentResultListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.rcppstudyresources.subject.SubjectAdapter;
import com.example.rcppstudyresources.subject.SubjectModel;

import java.util.ArrayList;
import java.util.List;

public class SubjectFragment extends Fragment {
    List<SubjectModel> subItems;
    String dept = new String();
    String[] subNames, subCodes;
    HomeActivity homeActivity;
    RecyclerView rv;
    ArrayList<SubjectModel> arrSubject;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_subject, container, false);
        homeActivity = (HomeActivity) getActivity();

        rv = view.findViewById(R.id.lstSubject);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        subItems = new ArrayList<>();
        arrSubject = new ArrayList<>();
        String sem = homeActivity.semesterSelected;
        
        switch (sem) {
            case "Semester I":
                subNames = new String[]{"Fundamentals of ICT", "Workshop Practice", "Engineering Graphics", "English", "Basic Physics", "Basic Chemistry", "Basic Mathematics"};
                subCodes = new String[]{"22001", "22002", "22003", "22101", "22102", "22102", "22103"};
                break;

            case "Semester II":
                dept = homeActivity.deptSelected;
                switch (dept) {
                    case "CE":
                        subNames = new String[]{"Applied Mathematics", "Applied Science","Applied Mechanics","Construction Materials","Basic Surveying"};
                        subCodes = new String[]{"22201", "22202","22203","22204","22205"};
                        break;

                    case "CO":
                        subNames = new String[]{"Elements of Electrical Engineering", "Applied Mathematics","Basic Electronics","Programming in C","Business Communication Using Computers","Computer Peripheral And Hardware Maintenance","Web Page Design With HTML"};
                        subCodes = new String[]{"22215", "22224","22225","22226","22009","22013","22014"};
                        break;

                    case "ME":
                        subNames = new String[]{"Applied Science", "Applied Mechanics","Applied Mathematics","Engineering Drawing"};
                        subCodes = new String[]{"22202", "22203","22206","22207"};
                        break;

                    case "EE":
                        subNames = new String[]{"Applied Mathematics", "Applied Science","Fundamentals of Electrical Engineering","Elements of Electronics","Basic Mechanical Engineering"};
                        subCodes = new String[]{"22210", "22211","22212","22213","22214"};
                        break;
                }
                break;

            case "Semester III":
                dept = homeActivity.deptSelected;
                switch (dept) {
                    case "CE":
                        subNames = new String[]{"Advance surveying", "Highway Engineering","Mechanics of Structures","Building Construction","Concrete Technology"};
                        subCodes = new String[]{"22301", "22302","22303","22304","22305"};
                        break;

                    case "CO":
                        subNames = new String[]{"Object Oriented Programming using C++", "Data Structures using C", "Computer Graphics", "Database Management System", "Digital Techniques"};
                        subCodes = new String[]{"22316", "22317", "22318", "22319", "22320"};
                        break;

                    case "ME":
                        subNames = new String[]{"Strength of Materials", "Basic Electrical And Electronics Engineering","Thermal Engineering","Mechanical Working Drawing","Engineering Metrology","Mechanical Engineering Materials"};
                        subCodes = new String[]{"22306", "22310","22337","22341","22342","22343"};
                        break;

                    case "EE":
                        subNames = new String[]{"Electrical Circuits", "Electrical and Electronic Measurement","Fundamentals of Power Electronics","Electrical Power Generation","Electrical Materials and Wiring Practice"};
                        subCodes = new String[]{"22324", "22325","22326","22327","22328"};
                        break;
                }
                break;

            case "Semester IV":
                dept = homeActivity.deptSelected;
                switch (dept) {
                    case "CE":
                        subNames = new String[]{"Hydraulics ", "Theory of Structures","Railway and Bridge Engineering","GEO Technical Engineering","Building Planning and Drawing","Environmental Studies "};
                        subCodes = new String[]{"22401","22402","22403","22404","22405","22447"};
                        break;

                    case "CO":
                        subNames = new String[]{"GUI Based Programming using VB.NET", "Java Programming", "Software Engineering", "Data Communication and Computer Network", "Microprocessors"};
                        subCodes = new String[]{"22034", "22412", "22413", "22414", "22415"};
                        break;

                    case "ME":
                        subNames = new String[]{"Theory of Mechanics", "Mechanical Engineering Measurements","Fluid Mechanics and Machinery","Manufacturing Process","Environmental Studies"};
                        subCodes = new String[]{"22438", "22443","22445","22446","22447"};
                        break;

                    case "EE":
                        subNames = new String[]{"Electric Motors and Transformers", "Electrical Power and Distribution","Industrial Measurement","Digital Electronics and Microcontroller Application","Environmental Studies"};
                        subCodes = new String[]{"22418", "22419","22420","22421","22447"};
                        break;
                }
                break;

            case "Semester V":
                dept = homeActivity.deptSelected;
                switch (dept) {
                    case "CE":
                        subNames = new String[]{"Water Resource Engineering", "Design of Steel and RCC Structure","Estimating and Costing","Public Health Engineering","Ruler Development "};
                        subCodes = new String[]{"22501", "22502", "22503", "22504", "22505"};
                        break;

                    case "CO":
                        subNames = new String[]{"Environmental Studies", "Operating System", "Advanced Java Programming", "Software Testing", "Client Side Scripting Programming using JavaScript", "Capstone Project-Planning"};
                        subCodes = new String[]{"22447", "22516", "22517", "22518", "22519", "22520"};
                        break;

                    case "ME":
                        subNames = new String[]{"Management ", "Power Engineering and Refrigeration","Advance Manufacturing Process","Elements of Machine Designing","Tool Engineering","Power Plant Engineering"};
                        subCodes = new String[]{"22509", "22562", "22563", "22564", "22565", "22566"};
                        break;

                    case "EE":
                        subNames = new String[]{"Management", "Industrial AC Machines","SwitchGear and Protection","Energy Conservation and Protection","Elements of Industrial Automation"};
                        subCodes = new String[]{"22509", "22523","22524","22525","22526"};
                        break;
                }
                break;

            case "Semester VI":
                dept = homeActivity.deptSelected;
                switch (dept) {
                    case "CE":
                        subNames = new String[]{"Management", "Contracts and Accounts","Maintenance and Repairs of Structures ","Emerging Trends in Civil Engineering","Solid Waste Management"};
                        subCodes = new String[]{"22509", "22601", "22602", "22602", "22603", "22604", "22605"};
                        break;

                    case "CO":
                        subNames = new String[]{"Management", "Programming in Python","Mobile Application Development","Emerging Trends in Computer and Information Technology","WEB Base Application Development With PHP"};
                        subCodes = new String[]{"22509", "22616", "22617", "22618", "22619"};
                        break;

                    case "ME":
                        subNames = new String[]{"Emerging Trends in Mechanical Engineering","Industrial Hydraulics and Pneumatics","Automobile Engineering","Industrial Engineering and Quality Control", "Renewable Energy Technology"};
                        subCodes = new String[]{"22652","22655","22656","22657","22661"};
                        break;

                    case "EE":
                        subNames = new String[]{"Maintenance of Electrical Equipment", "Utilization of Electrical Energy","Electrical Estimation and Contracting","Emerging Trends in Electrical Engineering","Electric Substation Practices"};
                        subCodes = new String[]{"22625", "22626", "22627", "22628", "22633"};
                        break;
                }
                break;

            default:
                subNames = new String[]{""};
                subCodes = new String[]{""};
        }

        SubjectModel subModel;
        for (int iTmp = 0; iTmp < subNames.length; iTmp++)
        {
            subModel = new SubjectModel(subNames[iTmp], subCodes[iTmp]);
            arrSubject.add(subModel);
        }

        SubjectAdapter subjectAdapter = new SubjectAdapter(requireContext(), arrSubject);
        rv.setAdapter(subjectAdapter);

        return view;
    }
}