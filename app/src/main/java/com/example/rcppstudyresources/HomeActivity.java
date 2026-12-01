package com.example.rcppstudyresources;

//import androidx.annotation.NonNull;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
//import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
//import android.view.MenuItem;

import com.example.rcppstudyresources.databinding.ActivityHomeBinding;
//import com.google.android.material.navigation.NavigationBarView;

public class HomeActivity extends AppCompatActivity {
    public FragmentManager fragmentManager;
    public Fragment fragment;

    private ActivityHomeBinding binding;
    public String deptSelected, semesterSelected, subjectCodeSelected, subjectFolderSelected, userChoice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        replaceFragment(new HomeFragment());

        binding.bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.miHome) {
                replaceFragment(new HomeFragment());
            } else if (item.getItemId() == R.id.miNotifications) {
                replaceFragment(new NotificationFragment());
            } else if (item.getItemId() == R.id.miDownloads) {
                replaceFragment(new DownloadsFragment());
            } else if (item.getItemId() == R.id.miMore) {
                replaceFragment(new MoreFragment());
            }
            return true;
        });
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.hsf, fragment);
        fragmentTransaction.commit();
    }

    public void showHomeFragment() {
        fragment = new HomeFragment();
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.animator.enter_anim, R.animator.exit_anim).replace(R.id.hsf, fragment).commit();
    }

    public void showSemesterFragment() {
        fragment = new SemesterFragment();
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.animator.enter_anim, R.animator.exit_anim).replace(R.id.hsf, fragment).addToBackStack(null).commit();
    }

    public void showSubjectFragment() {
        fragment = new SubjectFragment();
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.animator.enter_anim, R.animator.exit_anim).replace(R.id.hsf, fragment).addToBackStack(null).commit();
    }

    public void showSubjectFolderFragment() {
        fragment = new SubjectFoldersFragment();
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.animator.enter_anim, R.animator.exit_anim).replace(R.id.hsf, fragment).addToBackStack(null).commit();
    }

    public void showSubjectDataFragment() {
        fragment = new SubjectDataFragment();
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.animator.enter_anim, R.animator.exit_anim).replace(R.id.hsf, fragment).addToBackStack(null).commit();
    }
}