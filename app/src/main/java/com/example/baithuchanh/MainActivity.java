package com.example.baithuchanh;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    TextView txtDisplay;
    double firstValue = 0;
    String operator = "";
    boolean isNewInput = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtDisplay = findViewById(R.id.txtDisplay);
    }

    // Bấm số
    public void onNumberClick(View view) {
        Button btn = (Button) view;
        String number = btn.getText().toString();

        if (isNewInput) {
            txtDisplay.setText(number);
            isNewInput = false;
        } else {
            txtDisplay.append(number);
        }
    }

    // Bấm phép toán
    public void onOperatorClick(View view) {
        try {
            firstValue = Double.parseDouble(txtDisplay.getText().toString());
            operator = ((Button) view).getText().toString();
            isNewInput = true;
        } catch (Exception e) {
            Toast.makeText(this, "Dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    // Bấm =
    public void onEqualClick(View view) {
        try {
            double secondValue = Double.parseDouble(txtDisplay.getText().toString());
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstValue + secondValue;
                    break;
                case "-":
                    result = firstValue - secondValue;
                    break;
                case "*":
                    result = firstValue * secondValue;
                    break;
                case "/":
                    if (secondValue == 0) {
                        Toast.makeText(this, "Không thể chia cho 0", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    result = firstValue / secondValue;
                    break;
            }

            txtDisplay.setText(String.valueOf(result));
            isNewInput = true;

        } catch (Exception e) {
            Toast.makeText(this, "Lỗi tính toán", Toast.LENGTH_SHORT).show();
        }
    }

    // Bấm C
    public void onClearClick(View view) {
        txtDisplay.setText("0");
        firstValue = 0;
        operator = "";
        isNewInput = true;
    }
}
