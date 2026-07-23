package com.example.hostelcare.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.hostelcare.api.ApiService;
import com.example.hostelcare.api.RetrofitClient;
import com.example.hostelcare.model.Booking;
import com.example.hostelcare.model.Hostel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GuestRepository {
    private ApiService apiService;

    public GuestRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<List<Hostel>> getAllHostels(String city) {
        MutableLiveData<List<Hostel>> data = new MutableLiveData<>();
        apiService.getAllHostels(city).enqueue(new Callback<List<Hostel>>() {
            @Override
            public void onResponse(Call<List<Hostel>> call, Response<List<Hostel>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<Hostel>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<List<Booking>> getBookings(String token) {
        MutableLiveData<List<Booking>> data = new MutableLiveData<>();
        apiService.getGuestBookings("Bearer " + token).enqueue(new Callback<List<Booking>>() {
            @Override
            public void onResponse(Call<List<Booking>> call, Response<List<Booking>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<Booking>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }
}