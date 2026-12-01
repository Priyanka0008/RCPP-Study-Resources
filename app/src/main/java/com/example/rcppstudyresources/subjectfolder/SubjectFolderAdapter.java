package com.example.rcppstudyresources.subjectfolder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rcppstudyresources.HomeActivity;
import com.example.rcppstudyresources.R;

import java.util.ArrayList;

public class SubjectFolderAdapter extends RecyclerView.Adapter<SubjectFolderAdapter.ViewHolder> {
    Context context;
    ArrayList<SubjectFolderModel> arrSubjectFolder;

    public SubjectFolderAdapter(Context context, ArrayList<SubjectFolderModel> arrSubjectFolder){
        this.context = context;
        this.arrSubjectFolder = arrSubjectFolder;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.subject_folder_row, parent, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final SubjectFolderModel subjectFolderModel = arrSubjectFolder.get(position);

        holder.txtSubjectFolderName.setText(subjectFolderModel.getSubjectFolderName());
        holder.cvSubjectFolder.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                HomeActivity homeActivity = (HomeActivity) context;
                homeActivity.subjectFolderSelected = subjectFolderModel.getSubjectFolderName();
                homeActivity.showSubjectDataFragment();
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrSubjectFolder.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtSubjectFolderName;
        CardView cvSubjectFolder;

        public ViewHolder(View itemView){
            super(itemView);

            txtSubjectFolderName = itemView.findViewById(R.id.txtSubjectFolderName);
            cvSubjectFolder= itemView.findViewById(R.id.cvSubjectFolder);
        }
    }
}
