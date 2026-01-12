package com.example.baithuchanh;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.baithuchanh.presenter.LoginPresenter;
import com.example.baithuchanh.view.LoginView;

public class MainActivity extends AppCompatActivity implements LoginView {

    EditText edtUser, edtPass;
    Button btnLogin;
    ProgressBar progressBar;

    LoginPresenter presenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUser = findViewById(R.id.edtUser);
        edtPass = findViewById(R.id.edtPass);
        btnLogin = findViewById(R.id.btnLogin);
        progressBar = findViewById(R.id.progressBar);

        presenter = new LoginPresenter(this);

        btnLogin.setOnClickListener(v -> {
            presenter.login(
                    edtUser.getText().toString(),
                    edtPass.getText().toString()
            );
        });
    }

    @Override
    public void showLoading() {
        progressBar.setVisibility(ProgressBar.VISIBLE);
    }

    @Override
    public void hideLoading() {
        progressBar.setVisibility(ProgressBar.GONE);
    }

    @Override
    public void loginSuccess() {
        Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void loginError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
