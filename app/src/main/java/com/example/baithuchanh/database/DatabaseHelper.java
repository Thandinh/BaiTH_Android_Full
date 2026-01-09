package com.example.baithuchanh.database;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

import com.example.baithuchanh.model.Student;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "student.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "email TEXT)";
        db.execSQL(sql);

        for (int i = 1; i <= 10; i++) {
            db.execSQL("INSERT INTO students(name,email) VALUES " +
                    "('Student " + i + "','student" + i + "@gmail.com')");
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS students");
        onCreate(db);
    }

    // CREATE
    public void addStudent(Student s) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", s.getName());
        cv.put("email", s.getEmail());
        db.insert("students", null, cv);
        db.close();
    }

    // READ
    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM students", null);

        if (c.moveToFirst()) {
            do {
                list.add(new Student(
                        c.getInt(0),
                        c.getString(1),
                        c.getString(2)
                ));
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }

    // UPDATE
    public void updateStudent(Student s) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", s.getName());
        cv.put("email", s.getEmail());
        db.update("students", cv, "id=?", new String[]{String.valueOf(s.getId())});
        db.close();
    }

    // DELETE
    public void deleteStudent(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("students", "id=?", new String[]{String.valueOf(id)});
        db.close();
    }
}
