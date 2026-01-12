package com.example.baithuchanh;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ProgressBar progressBar;
    TextView txtProgress, txtAirplane;
    Button btnPlay;

    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        progressBar = findViewById(R.id.progressBar);
        txtProgress = findViewById(R.id.txtProgress);
        txtAirplane = findViewById(R.id.txtAirplane);
        btnPlay = findViewById(R.id.btnPlay);

        // Hiển thị trạng thái Airplane Mode ngay khi mở app
        boolean isOn = Settings.Global.getInt(
                getContentResolver(),
                Settings.Global.AIRPLANE_MODE_ON, 0) != 0;

        txtAirplane.setText(isOn ? "Airplane Mode: ON ✈️" : "Airplane Mode: OFF 📡");

        // Bấm Play
        btnPlay.setOnClickListener(v -> {
            startService(new Intent(this, MusicService.class));
            startProgress();
        });

        // Đăng ký lắng nghe Airplane Mode
        registerReceiver(airplaneReceiver,
                new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED));
    }

    // Cập nhật ProgressBar theo nhạc
    private void startProgress() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (MusicService.player != null && MusicService.player.isPlaying()) {
                    int current = MusicService.player.getCurrentPosition();
                    int total = MusicService.player.getDuration();

                    int percent = current * 100 / total;
                    progressBar.setProgress(percent);
                    txtProgress.setText(percent + "%");
                }
                handler.postDelayed(this, 500);
            }
        }, 500);
    }

    // Broadcast Receiver
    BroadcastReceiver airplaneReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            boolean isOn = intent.getBooleanExtra("state", false);
            txtAirplane.setText(isOn ? "Airplane Mode: ON ✈️" : "Airplane Mode: OFF 📡");
        }
    };

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(airplaneReceiver);
    }
}
