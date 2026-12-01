package com.example.rcppstudyresources.subject;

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

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.ViewHolder> {
    Context context;
    ArrayList<SubjectModel> arrSubject;

    public SubjectAdapter(Context context, ArrayList<SubjectModel> arrSubject){
        this.context = context;
        this.arrSubject = arrSubject;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.subject_row, parent, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final SubjectModel subjectModel = arrSubject.get(position);

        holder.txtSubjectName.setText(subjectModel.getSubjectName());
        holder.txtSubjectCode.setText(subjectModel.getSubjectCode());

        holder.cvSubject.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                HomeActivity homeActivity = (HomeActivity) context;
                homeActivity.subjectCodeSelected = subjectModel.getSubjectCode();
                homeActivity.showSubjectFolderFragment();
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrSubject.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtSubjectName;
        TextView txtSubjectCode;
        CardView cvSubject;

        public ViewHolder(View itemView){
            super(itemView);

            txtSubjectName = itemView.findViewById(R.id.txtSubjectName);
            txtSubjectCode = itemView.findViewById(R.id.txtSubjectCode);
            cvSubject = itemView.findViewById(R.id.cvSubject);
        }
    }
}
