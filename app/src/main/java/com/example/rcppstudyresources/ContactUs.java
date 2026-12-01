package com.example.rcppstudyresources;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ContactUs extends Fragment {

    private DatabaseReference mDatabase;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_contact_us, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize Firebase Realtime Database
        mDatabase = FirebaseDatabase.getInstance().getReference();

        EditText editTextName = view.findViewById(R.id.editTextName);
        EditText editTextEmail = view.findViewById(R.id.editTextEmail);
        EditText editTextMessage = view.findViewById(R.id.editTextMessage);
        Button buttonSubmit = view.findViewById(R.id.buttonSubmit);

        buttonSubmit.setOnClickListener(v -> {
            String name = editTextName.getText().toString().trim();
            String email = editTextEmail.getText().toString().trim();
            String message = editTextMessage.getText().toString().trim();

            if (!name.isEmpty() && !email.isEmpty() && !message.isEmpty()) {
                // Create a new ContactMessage object
                ContactMessage contactMessage = new ContactMessage(name, email, message);

                // Store the ContactMessage object in the database with the name as the unique identifier
                mDatabase.child("contact_messages").child(name).setValue(contactMessage);

                // Display a toast message indicating successful submission
                Toast.makeText(getContext(), "Message sent successfully!", Toast.LENGTH_SHORT).show();

                // Clear the EditText fields after submission
                editTextName.setText("");
                editTextEmail.setText("");
                editTextMessage.setText("");
            } else {
                Toast.makeText(getContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
