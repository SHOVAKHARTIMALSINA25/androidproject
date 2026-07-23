package com.example.hostelcare.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.hostelcare.model.LoginResponse;
import com.example.hostelcare.repository.AuthRepository;

public class LoginViewModel extends ViewModel {
    private AuthRepository authRepository;

    public LoginViewModel() {
        authRepository = new AuthRepository();
    }

    public LiveData<LoginResponse> login(String email, String password) {
        return authRepository.login(email, password);
    }
}