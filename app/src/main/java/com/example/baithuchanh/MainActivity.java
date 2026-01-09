package com.example.baithuchanh;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

import com.example.baithuchanh.adapter.StudentAdapter;
import com.example.baithuchanh.database.DatabaseHelper;
import com.example.baithuchanh.model.Student;

import android.view.View;
import android.widget.EditText;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnAdd;
    DatabaseHelper db;
    ArrayList<Student> list;
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);

        db = new DatabaseHelper(this);
        list = db.getAllStudents();

        adapter = new StudentAdapter(this, list, new StudentAdapter.OnItemListener() {
            @Override
            public void onEdit(Student s) {
                showDialog(s);
            }

            @Override
            public void onDelete(Student s) {
                confirmDelete(s);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> showDialog(null));
    }

    private void showDialog(Student s) {
        View view = getLayoutInflater().inflate(R.layout.dialog_student, null);
        EditText name = view.findViewById(R.id.edtName);
        EditText email = view.findViewById(R.id.edtEmail);

        if (s != null) {
            name.setText(s.getName());
            email.setText(s.getEmail());
        }

        new AlertDialog.Builder(this)
                .setTitle(s == null ? "Thêm sinh viên" : "Sửa sinh viên")
                .setView(view)
                .setPositiveButton("Lưu", (d, w) -> {
                    if (s == null)
                        db.addStudent(new Student(name.getText().toString(), email.getText().toString()));
                    else {
                        s.setName(name.getText().toString());
                        s.setEmail(email.getText().toString());
                        db.updateStudent(s);
                    }
                    reload();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void confirmDelete(Student s) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa")
                .setMessage("Xóa sinh viên này?")
                .setPositiveButton("Xóa", (d, w) -> {
                    db.deleteStudent(s.getId());
                    reload();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void reload() {
        list.clear();
        list.addAll(db.getAllStudents());
        adapter.notifyDataSetChanged();
    }
}
