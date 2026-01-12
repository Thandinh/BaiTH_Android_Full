package com.example.baithuchanh.presenter;

import android.os.Handler;

import com.example.baithuchanh.model.User;
import com.example.baithuchanh.view.LoginView;

public class LoginPresenter {

    private LoginView view;

    public LoginPresenter(LoginView view) {
        this.view = view;
    }

    public void login(String username, String password) {
        view.showLoading();

        new Handler().postDelayed(() -> {
            User user = new User(username, password);

            view.hideLoading();

            if (user.isValid()) {
                view.loginSuccess();
            } else {
                view.loginError("Sai tài khoản hoặc mật khẩu");
            }

        }, 1500);
    }
}
