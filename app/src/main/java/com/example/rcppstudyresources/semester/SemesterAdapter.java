package com.example.rcppstudyresources.semester;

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

public class SemesterAdapter extends RecyclerView.Adapter<SemesterAdapter.ViewHolder> {
    Context context;
    ArrayList<SemesterModel> arrSemester;

    public SemesterAdapter(Context context, ArrayList<SemesterModel> arrSemester){
        this.context = context;
        this.arrSemester = arrSemester;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.semester_row, parent, false);
        ViewHolder viewHolder = new ViewHolder(v);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final SemesterModel semesterModel = arrSemester.get(position);

        String semName = semesterModel.getSemesterName();

        holder.txtSemester.setText(semName);
        holder.cvSemester.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                HomeActivity homeActivity = (HomeActivity) context;
                homeActivity.semesterSelected = semName;
                homeActivity.showSubjectFragment();
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrSemester.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtSemester;
        CardView cvSemester;

        public ViewHolder(View itemView){
            super(itemView);

            txtSemester = itemView.findViewById(R.id.txtSemesterName);
            cvSemester = itemView.findViewById(R.id.cvSemester);
        }
    }
}
