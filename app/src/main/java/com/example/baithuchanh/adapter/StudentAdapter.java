package com.example.baithuchanh.adapter;

import android.content.Context;
import android.view.*;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.baithuchanh.R;
import com.example.baithuchanh.model.Student;

import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {

    public interface OnItemListener {
        void onEdit(Student s);
        void onDelete(Student s);
    }

    Context context;
    ArrayList<Student> list;
    OnItemListener listener;

    public StudentAdapter(Context context, ArrayList<Student> list, OnItemListener listener) {
        this.context = context;
        this.list = list;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_student, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int pos) {
        Student s = list.get(pos);
        h.txtName.setText(s.getName());
        h.txtEmail.setText(s.getEmail());

        h.itemView.setOnClickListener(v -> listener.onEdit(s));
        h.itemView.setOnLongClickListener(v -> {
            listener.onDelete(s);
            return true;
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtEmail;

        public ViewHolder(View v) {
            super(v);
            txtName = v.findViewById(R.id.txtName);
            txtEmail = v.findViewById(R.id.txtEmail);
        }
    }
}
