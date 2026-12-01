package com.example.rcppstudyresources;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.google.firebase.auth.FirebaseAuth;

public class MoreFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_more, container, false);

        TextView txtLogout = view.findViewById(R.id.btnLogout);
        txtLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();

                startActivity(new Intent(requireContext(), MainActivity.class));
                requireActivity().finish();
            }
        });

        TextView txtUpload = view.findViewById(R.id.txtUpload);
        txtUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(requireContext(), UploadActivity.class));
            }
        });

        TextView txtAboutUs = view.findViewById(R.id.txtAboutUs);
        txtAboutUs.setOnClickListener(v->{
            FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();

            // Begin a transaction
            fragmentManager.beginTransaction()
                    // Replace the container with the new fragment
                    .replace(R.id.hsf, new AboutFragment())
                    // Add the transaction to the back stack
                    .addToBackStack(null)
                    // Commit the transaction
                    .commit();
        });
        TextView txtContactUs = view.findViewById(R.id.txtContactUs);
        txtContactUs.setOnClickListener(v->{
            FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();

            // Begin a transaction
            fragmentManager.beginTransaction()
                    // Replace the container with the new fragment
                    .replace(R.id.hsf, new ContactUs())
                    // Add the transaction to the back stack
                    .addToBackStack(null)
                    // Commit the transaction
                    .commit();
        });

        return view;

    }
}
