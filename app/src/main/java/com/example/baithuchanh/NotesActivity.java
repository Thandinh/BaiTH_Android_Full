package com.example.baithuchanh;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.example.baithuchanh.database.DatabaseHandler;

import java.util.ArrayList;

public class NotesActivity extends AppCompatActivity {

    EditText edtNote;
    Button btnSave;
    ListView lvNotes;

    DatabaseHandler db;
    ArrayAdapter<String> adapter;
    ArrayList<String> noteList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        edtNote = findViewById(R.id.edtNote);
        btnSave = findViewById(R.id.btnSave);
        lvNotes = findViewById(R.id.lvNotes);

        db = new DatabaseHandler(this);

        loadNotes();

        // Lưu ghi chú
        btnSave.setOnClickListener(v -> {
            String content = edtNote.getText().toString().trim();

            if (content.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập ghi chú", Toast.LENGTH_SHORT).show();
                return;
            }

            db.addNote(content);
            edtNote.setText("");
            loadNotes();
        });

        // Xóa ghi chú khi click giữ
        lvNotes.setOnItemLongClickListener((parent, view, position, id) -> {
            String note = noteList.get(position);
            db.deleteNote(note);
            loadNotes();
            Toast.makeText(this, "Đã xóa ghi chú", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void loadNotes() {
        noteList = db.getAllNotes();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, noteList);
        lvNotes.setAdapter(adapter);
    }
}
