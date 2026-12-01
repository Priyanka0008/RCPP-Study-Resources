package com.example.rcppstudyresources;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

public class UploadActivity extends AppCompatActivity {
    RadioButton radioCo, radioEe, radioMe, radioCe;
    RadioButton radio1, radio2, radio3, radio4, radio5, radio6;
    TextView lblSelectSubject;
    RadioButton radioSub1, radioSub2, radioSub3, radioSub4, radioSub5, radioSub6, radioSub7;
    HorizontalScrollView horizontalScrollViewSelectSubject;
    RadioGroup radioGroupBranch, radioGroupSemester, radioGroupSubject, radioGroupType;
    String selectedBranch, selectedSubject, selectedSemester, selectedType;

    private static final int PICK_FILE_REQUEST_CODE = 1000;
    // Your Firebase Storage reference
    private StorageReference storageRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_upload);

        // Initialize Firebase Storage
        storageRef = FirebaseStorage.getInstance().getReference();

        radioGroupBranch = findViewById(R.id.branchRadioGroup);
        radioGroupSemester = findViewById(R.id.semesterRadioGroup);
        radioGroupSubject = findViewById(R.id.subjectRadioGroup);
        radioGroupType = findViewById(R.id.typeRadioGroup);

        radioCo = findViewById(R.id.radioCo);
        radioCo.setOnClickListener(v -> {
            updateResources();
        });
        radioEe = findViewById(R.id.radioEe);
        radioEe.setOnClickListener(v -> {
            updateResources();
        });

        radioMe = findViewById(R.id.radioMe);
        radioMe.setOnClickListener(v -> {
            updateResources();
        });

        radioCe = findViewById(R.id.radioCe);
        radioCe.setOnClickListener(v -> {
            updateResources();
        });

        radio1 = findViewById(R.id.radio1);
        radio1.setOnClickListener(v -> {
            updateResources();
        });

        radio2 = findViewById(R.id.radio2);
        radio2.setOnClickListener(v -> {
            updateResources();
        });

        radio3 = findViewById(R.id.radio3);
        radio3.setOnClickListener(v -> {
            updateResources();
        });

        radio4 = findViewById(R.id.radio4);
        radio4.setOnClickListener(v -> {
            updateResources();
        });

        radio5 = findViewById(R.id.radio5);
        radio5.setOnClickListener(v -> {
            updateResources();
        });

        radio6 = findViewById(R.id.radio6);
        radio6.setOnClickListener(v -> {
            updateResources();
        });

        lblSelectSubject = findViewById(R.id.lblSelectSubject);
        radioSub1 = findViewById(R.id.radioSubject1);
        radioSub2 = findViewById(R.id.radioSubject2);
        radioSub3 = findViewById(R.id.radioSubject3);
        radioSub4 = findViewById(R.id.radioSubject4);
        radioSub5 = findViewById(R.id.radioSubject5);
        radioSub6 = findViewById(R.id.radioSubject6);
        radioSub7 = findViewById(R.id.radioSubject7);

        horizontalScrollViewSelectSubject = findViewById(R.id.scrollViewSubjects);

        // Your existing code for button click listener
        findViewById(R.id.selectFileButton).setOnClickListener(view -> {
            if (radioGroupBranch.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Select Branch First", Toast.LENGTH_SHORT).show();
                return;
            }
            if (radioGroupSemester.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Select Semester First", Toast.LENGTH_SHORT).show();
                return;
            }
            if (radioGroupSubject.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Select Subject First", Toast.LENGTH_SHORT).show();
                return;
            }
            if (radioGroupType.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Select Type First", Toast.LENGTH_SHORT).show();
                return;
            }

            // Open file picker when the button is clicked
            openFilePicker();
        });
    }

    private void openFilePicker() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*"); // Allow all file types
        startActivityForResult(intent, PICK_FILE_REQUEST_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_FILE_REQUEST_CODE && resultCode == Activity.RESULT_OK && data != null) {
            Uri selectedFileUri = data.getData();
            if (selectedFileUri != null) {
                // Here, you can handle the selected file
                // For example, you can store the file in Firebase Storage
                uploadFileToFirebaseStorage(selectedFileUri);
            }
        }
    }

    private void uploadFileToFirebaseStorage(Uri fileUri) {
        // Constructing the path for uploading to Firebase Storage
        String branch = selectedBranch.toUpperCase();
        String semester = selectedSemester;

        if (radioGroupSubject.getCheckedRadioButtonId() != -1) {
            if (radioSub1.isChecked())
                selectedSubject = radioSub1.getText().toString();
            else if (radioSub2.isChecked())
            selectedSubject = radioSub2.getText().toString();
            else if (radioSub3.isChecked())
                selectedSubject = radioSub3.getText().toString();
            else if (radioSub4.isChecked())
                selectedSubject = radioSub4.getText().toString();
            else if (radioSub5.isChecked())
                selectedSubject = radioSub5.getText().toString();
            else if (radioSub6.isChecked())
                selectedSubject = radioSub6.getText().toString();
            else if (radioSub7.isChecked())
                selectedSubject = radioSub7.getText().toString();
        }

        // Get the selected file type from the radio group
        int selectedTypeId = radioGroupType.getCheckedRadioButtonId();

        if (selectedTypeId != -1) {
            RadioButton selectedTypeRadioButton = findViewById(selectedTypeId);
            selectedType = selectedTypeRadioButton.getText().toString();
        }

        String type = selectedSubject + "/" + selectedType;

        // Constructing the reference path
        String storagePath = branch + "/" + semester + "/" + type;

        // Get a reference to the location where we'll upload the file
        StorageReference fileRef = storageRef.child(storagePath).child(fileUri.getLastPathSegment());

        // Upload file to Firebase Storage
        fileRef.putFile(fileUri)
                .addOnSuccessListener(taskSnapshot -> {
                    // File uploaded successfully
                    Toast.makeText(this, "File uploaded successfully", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    // Handle unsuccessful uploads
                    Toast.makeText(this, "Failed to upload file: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void updateResources() {
        if (radioCo.isChecked()) {
            selectedBranch = "CO";
            if (radio1.isChecked() || radio2.isChecked() || radio3.isChecked() || radio4.isChecked() || radio5.isChecked() || radio6.isChecked()) {
                lblSelectSubject.setVisibility(View.VISIBLE);
                horizontalScrollViewSelectSubject.setVisibility(View.VISIBLE);
            }
            if (radio1.isChecked()) {
                selectedSemester = "1";
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub7.setVisibility(View.VISIBLE);
                radioSub1.setText("ICT");
                radioSub2.setText("WPC");
                radioSub3.setText("EGM");
                radioSub4.setText("English");
                radioSub5.setText("BP");
                radioSub6.setText("BC");
                radioSub7.setText("BM");
            } else if (radio2.isChecked()) {
                selectedSemester = "2";
                // CO sem 2
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub7.setVisibility(View.VISIBLE);
                radioSub1.setText("EEE");
                radioSub2.setText("AMI");
                radioSub3.setText("BEC");
                radioSub4.setText("PIC");
                radioSub5.setText("BCC");
                radioSub6.setText("CPH");
                radioSub7.setText("WPD");
            } else if(radio3.isChecked()) {
                selectedSemester = "3";
                // CO Sem 3
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("OOP");
                radioSub2.setText("DSU");
                radioSub3.setText("CGR");
                radioSub4.setText("DMS");
                radioSub5.setText("DTE");

            } else if(radio4.isChecked()) {
                selectedSemester = "4";
                // CO Sem 4
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("GUI");
                radioSub2.setText("JPR");
                radioSub3.setText("SEN");
                radioSub4.setText("DCC");
                radioSub5.setText("MIC");
            } else if (radio5.isChecked()) {
                selectedSemester = "5";
                // CO Sem 5
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("EST");
                radioSub2.setText("OSY");
                radioSub3.setText("AJP");
                radioSub4.setText("STE");
                radioSub5.setText("CSS");
                radioSub6.setText("CPP");

            } else if(radio6.isChecked()) {
                selectedSemester = "6";
                // CO Sem 6
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("MGT");
                radioSub2.setText("PWP");
                radioSub3.setText("MAD");
                radioSub4.setText("ETI");
                radioSub5.setText("WBP");
            }
        } else if (radioEe.isChecked()) {
            selectedBranch = "EE";
            if (radio1.isChecked() || radio2.isChecked() || radio3.isChecked() || radio4.isChecked() || radio5.isChecked() || radio6.isChecked()) {
                lblSelectSubject.setVisibility(View.VISIBLE);
                horizontalScrollViewSelectSubject.setVisibility(View.VISIBLE);
            }
            if (radio1.isChecked()) {
                selectedSemester = "1";
                // EE Sem 1
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub7.setVisibility(View.VISIBLE);
                radioSub1.setText("ICT");
                radioSub2.setText("WPS");
                radioSub3.setText("EGM");
                radioSub4.setText("English");
                radioSub5.setText("BP");
                radioSub6.setText("BC");
                radioSub7.setText("BM");
            } else if (radio2.isChecked()) {
                selectedSemester = "2";
                // EE Sem 2
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("AMI");
                radioSub2.setText("AS");
                radioSub3.setText("FEE");
                radioSub4.setText("EEL");
                radioSub5.setText("BME");

            } else if(radio3.isChecked()) {
                selectedSemester = "3";
                // EE Sem 3
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub7.setVisibility(View.VISIBLE);
                radioSub1.setText("ECI");
                radioSub2.setText("EEM");
                radioSub3.setText("FPE");
                radioSub4.setText("EPG");
                radioSub5.setText("EMW");

            } else if(radio4.isChecked()) {
                selectedSemester = "4";
                // EE Sem 4
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("EMT");
                radioSub2.setText("EDC");
                radioSub3.setText("IME");
                radioSub4.setText("DEM");
                radioSub5.setText("EST");

            } else if (radio5.isChecked()) {
                selectedSemester = "5";
                // EE Sem 5
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub7.setVisibility(View.VISIBLE);
                radioSub1.setText("MAN");
                radioSub2.setText("IAM");
                radioSub3.setText("SAP");
                radioSub4.setText("ECM");
                radioSub5.setText("EIA");

            } else if(radio6.isChecked()) {
                selectedSemester = "6";
                // EE Sem 6
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("MEE");
                radioSub2.setText("JEE");
                radioSub3.setText("EEC");
                radioSub4.setText("ETE");
                radioSub5.setText("ESP");

            }
        } else if (radioMe.isChecked()) {
            selectedBranch = "ME";
            if (radio1.isChecked() || radio2.isChecked() || radio3.isChecked() || radio4.isChecked() || radio5.isChecked() || radio6.isChecked()) {
                lblSelectSubject.setVisibility(View.VISIBLE);
                horizontalScrollViewSelectSubject.setVisibility(View.VISIBLE);
            }
            if (radio1.isChecked()) {
                selectedSemester = "1";
                // ME Sem 1
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub7.setVisibility(View.VISIBLE);
                radioSub1.setText("ICT");
                radioSub2.setText("WPC");
                radioSub3.setText("EGM");
                radioSub4.setText("English");
                radioSub5.setText("BP");
                radioSub6.setText("BC");
                radioSub7.setText("BM");
            } else if (radio2.isChecked()) {
                selectedSemester = "2";
                // ME Sem 2
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub1.setText("AS");
                radioSub2.setText("AM");
                radioSub3.setText("AMI");
                radioSub4.setText("EGM");

            } else if (radio3.isChecked()) {
                selectedSemester = "3";
                // ME Sem 3
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub1.setText("SOM");
                radioSub2.setText("BEE");
                radioSub3.setText("TEN");
                radioSub4.setText("MWM");
                radioSub5.setText("EME");
                radioSub6.setText("MEM");

            } else if (radio4.isChecked()) {
                selectedSemester = "4";
                // ME Sem 4
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("TOM");
                radioSub2.setText("MEM");
                radioSub3.setText("FMM");
                radioSub4.setText("MPR");
                radioSub5.setText("EST");

            } else if (radio5.isChecked()) {
                selectedSemester = "5";
                // ME Sem 5
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub1.setText("MAN");
                radioSub2.setText("PER");
                radioSub3.setText("AMP");
                radioSub4.setText("EMD");
                radioSub5.setText("EPE");
                radioSub6.setText("SMA");
            } else if (radio6.isChecked()) {
                selectedSemester = "6";
                // ME Sem 6
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("ETI");
                radioSub2.setText("IHP");
                radioSub3.setText("AEN");
                radioSub4.setText("ICE");
                radioSub5.setText("RET");

            }
        } else if (radioCe.isChecked()) {
            selectedBranch="CE";
            if (radio1.isChecked() || radio2.isChecked() || radio3.isChecked() || radio4.isChecked() || radio5.isChecked() || radio6.isChecked()) {
                lblSelectSubject.setVisibility(View.VISIBLE);
                horizontalScrollViewSelectSubject.setVisibility(View.VISIBLE);
            }
            if (radio1.isChecked()) {
                selectedSemester = "1";
                // CE Sem 1
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub7.setVisibility(View.VISIBLE);
                radioSub1.setText("ICT");
                radioSub2.setText("WPC");
                radioSub3.setText("EGM");
                radioSub4.setText("English");
                radioSub5.setText("BP");
                radioSub6.setText("BC");
                radioSub7.setText("BM");
            } else if (radio2.isChecked()) {
                selectedSemester = "2";
                // CE Sem 2
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("AMI");
                radioSub2.setText("AS");
                radioSub3.setText("AM");
                radioSub4.setText("CM");
                radioSub5.setText("BS");

            } else if(radio3.isChecked()) {
                selectedSemester = "3";
                // CE Sem 3
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub1.setText("AS");
                radioSub2.setText("HE");
                radioSub3.setText("MST");
                radioSub4.setText("BCN");
                radioSub5.setText("BCN");
                radioSub6.setText("CTE");

            } else if(radio4.isChecked()) {
                selectedSemester = "4";
                // CE Sem 4
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub6.setVisibility(View.VISIBLE);
                radioSub1.setText("HCS");
                radioSub2.setText("TST");
                radioSub3.setText("RBE");
                radioSub4.setText("GEO");
                radioSub5.setText("BPD");
                radioSub6.setText("EST");

            } else if (radio5.isChecked()) {
                selectedSemester = "5";
                // CE Sem 5
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("WRE");
                radioSub2.setText("RCC");
                radioSub3.setText("ECG");
                radioSub4.setText("PHE");
                radioSub5.setText("RDE");

            } else if(radio6.isChecked()) {
                selectedSemester = "6";
                // CE Sem 6
                radioSub1.setVisibility(View.VISIBLE);
                radioSub2.setVisibility(View.VISIBLE);
                radioSub3.setVisibility(View.VISIBLE);
                radioSub4.setVisibility(View.VISIBLE);
                radioSub5.setVisibility(View.VISIBLE);
                radioSub1.setText("MGT");
                radioSub2.setText("CAC");
                radioSub3.setText("MRS");
                radioSub4.setText("ETI");
                radioSub5.setText("SWM");

            }
        }
    }
}
