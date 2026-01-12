package com.example.baithuchanh.view;

public interface LoginView {
    void showLoading();
    void hideLoading();
    void loginSuccess();
    void loginError(String message);
}
