package com.example.hostelcare.repository;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.hostelcare.api.ApiService;
import com.example.hostelcare.api.RetrofitClient;
import com.example.hostelcare.model.LoginRequest;
import com.example.hostelcare.model.LoginResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {

    private ApiService apiService;

    public AuthRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<LoginResponse> login(String email, String password) {

        MutableLiveData<LoginResponse> loginData = new MutableLiveData<>();

        apiService.login(new LoginRequest(email, password))
                .enqueue(new Callback<LoginResponse>() {

                    @Override
                    public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {

                        Log.d("LOGIN", "HTTP CODE = " + response.code());

                        try {
                            if (response.errorBody() != null) {
                                Log.d("LOGIN", response.errorBody().string());
                            }
                        } catch (Exception e) {
                            Log.e("LOGIN", e.getMessage());
                        }

                        if (response.isSuccessful()) {
                            loginData.setValue(response.body());
                        } else {
                            loginData.setValue(null);
                        }
                    }

                    @Override
                    public void onFailure(Call<LoginResponse> call, Throwable t) {

                        Log.e("LOGIN", t.getMessage());

                        loginData.setValue(null);
                    }
                });

        return loginData;
    }
}