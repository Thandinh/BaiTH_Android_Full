package com.example.baithuchanh;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class HomeActivity extends AppCompatActivity {

    TextView txtWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        txtWelcome = findViewById(R.id.txtWelcome);

        // Nhận dữ liệu từ Intent
        String username = getIntent().getStringExtra("USERNAME");

        txtWelcome.setText("Xin chào, " + username);
    }
}
