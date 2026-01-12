package com.example.baithuchanh;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    TextView txtResult;
    Button btnLoad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtResult = findViewById(R.id.txtResult);
        btnLoad = findViewById(R.id.btnLoad);

        btnLoad.setOnClickListener(v -> loadData());
    }

    private void loadData() {
        new Thread(() -> {
            try {
                URL url = new URL("https://jsonplaceholder.typicode.com/posts");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));

                StringBuilder json = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    json.append(line);
                }

                reader.close();

                // Parse JSON
                JSONArray array = new JSONArray(json.toString());
                JSONObject firstPost = array.getJSONObject(0);
                String title = firstPost.getString("title");

                runOnUiThread(() -> txtResult.setText("First post title:\n" + title));

            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> txtResult.setText("Error: " + e.getMessage()));
            }
        }).start();
    }
}
