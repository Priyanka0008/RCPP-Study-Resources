package com.example.rcppstudyresources.subjectdata;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rcppstudyresources.HomeActivity;
import com.example.rcppstudyresources.R;
import com.example.rcppstudyresources.subjectfolder.SubjectFolderAdapter;

import java.util.ArrayList;
import java.util.List;

public class SubjectDataAdapter extends RecyclerView.Adapter<SubjectDataAdapter.ViewHolder> {
    Context context;
    ArrayList<SubjectDataModel> arrSubjectData;
    List<SubjectDataModel> yearItems;
    String semester, filePath, fileName, url;
    HomeActivity homeActivity;

    public SubjectDataAdapter(Context context, ArrayList<SubjectDataModel> arrSubjectData) {
        this.context = context;
        this.arrSubjectData = arrSubjectData;
    }

    @NonNull
    @Override
    public SubjectDataAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.subject_data_row, parent, false);
        SubjectDataAdapter.ViewHolder viewHolder = new SubjectDataAdapter.ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectDataAdapter.ViewHolder holder, int position) {
        final SubjectDataModel subjectDataModel = arrSubjectData.get(position);

        holder.txtSubjectDataName.setText(subjectDataModel.getSubjectName());
        if (holder.txtSubjectDataName.getText().equals("Coming Soon ..."))
        {
            holder.imgSubjectDataDownload.setVisibility(View.GONE);
        }
        HomeActivity homeActivity = (HomeActivity) context;

        switch (homeActivity.semesterSelected) {
            case "Semester I":
                semester = "1I";
                break;

            case "Semester II":
                semester = "2I";
                break;

            case "Semester III":
                semester = "3I";
                break;

            case "Semester IV":
                semester = "4I";
                break;

            case "Semester V":
                semester = "5I";
                break;

            case "Semester VI":
                semester = "6I";
                break;
        }

        holder.cvSubjectData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                homeActivity.userChoice= subjectDataModel.getSubjectName();

                if (homeActivity.userChoice.equals("Unit 1_Basics of C++")) {
                    Toast.makeText(homeActivity, "Refer a", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrSubjectData.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtSubjectDataName;
        CardView cvSubjectData;
        ImageView imgSubjectDataDownload;

        public ViewHolder(View itemView) {
            super(itemView);

            txtSubjectDataName = itemView.findViewById(R.id.txtSubjectDataName);
            cvSubjectData = itemView.findViewById(R.id.cvSubjectData);
            imgSubjectDataDownload = itemView.findViewById(R.id.imgSubjectDataDownload);
        }
    }
}
