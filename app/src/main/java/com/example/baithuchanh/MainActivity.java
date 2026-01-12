package com.example.baithuchanh;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ProgressBar progressBar;
    Button btnStart;
    TextView txtStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progressBar);
        btnStart = findViewById(R.id.btnStart);
        txtStatus = findViewById(R.id.txtStatus);

        btnStart.setOnClickListener(v -> startDownload());
    }

    private void startDownload() {
        progressBar.setProgress(0);
        txtStatus.setText("Downloading...");

        // Tạo Thread riêng (Worker Thread)
        new Thread(() -> {
            for (int i = 0; i <= 100; i++) {
                try {
                    Thread.sleep(100); // giả lập download
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                int progress = i;

                // Gửi dữ liệu về UI Thread
                runOnUiThread(() -> {
                    progressBar.setProgress(progress);
                    txtStatus.setText("Downloading... " + progress + "%");

                    if (progress == 100) {
                        txtStatus.setText("Download completed!");
                    }
                });
            }
        }).start();
    }
}
