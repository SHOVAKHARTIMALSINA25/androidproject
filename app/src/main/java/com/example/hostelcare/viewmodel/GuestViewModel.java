package com.example.hostelcare.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.hostelcare.model.Booking;
import com.example.hostelcare.model.Hostel;
import com.example.hostelcare.repository.GuestRepository;

import java.util.List;

public class GuestViewModel extends ViewModel {
    private GuestRepository repository;

    public GuestViewModel() {
        repository = new GuestRepository();
    }

    public LiveData<List<Hostel>> getTopHostels() {
        return repository.getAllHostels(null);
    }

    public LiveData<List<Booking>> getBookings(String token) {
        return repository.getBookings(token);
    }
}