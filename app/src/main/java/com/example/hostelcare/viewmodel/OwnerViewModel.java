package com.example.hostelcare.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.hostelcare.model.Booking;
import com.example.hostelcare.model.ChatThread;
import com.example.hostelcare.model.Complaint;
import com.example.hostelcare.model.Notice;
import com.example.hostelcare.model.OwnerDashboardResponse;
import com.example.hostelcare.model.Payment;
import com.example.hostelcare.model.Resident;
import com.example.hostelcare.model.Room;
import com.example.hostelcare.model.User;
import com.example.hostelcare.model.PasswordRequest;
import com.example.hostelcare.repository.OwnerRepository;

import java.util.List;

public class OwnerViewModel extends ViewModel {
    private OwnerRepository repository;

    public OwnerViewModel() {
        repository = new OwnerRepository();
    }

    public LiveData<OwnerDashboardResponse> getDashboardData(String token) {
        return repository.getDashboardData(token);
    }

    public LiveData<List<Room>> getRooms(String token) {
        return repository.getRooms(token);
    }

    public LiveData<Room> addRoom(String token, Room room) {
        return repository.addRoom(token, room);
    }

    public LiveData<List<Booking>> getBookings(String token) {
        return repository.getBookings(token);
    }

    public LiveData<Boolean> updateBookingStatus(String token, int id, String status) {
        return repository.updateBookingStatus(token, id, status);
    }

    public LiveData<List<Complaint>> getComplaints(String token) {
        return repository.getComplaints(token);
    }

    public LiveData<Boolean> updateComplaintStatus(String token, int id, String status) {
        return repository.updateComplaintStatus(token, id, status);
    }

    public LiveData<List<Resident>> getResidents(String token) {
        return repository.getResidents(token);
    }

    public LiveData<List<Notice>> getNotices(String token) {
        return repository.getNotices(token);
    }

    public LiveData<List<Payment>> getPayments(String token) {
        return repository.getPayments(token);
    }

    public LiveData<List<ChatThread>> getChatThreads(String token) {
        return repository.getChatThreads(token);
    }

    public LiveData<User> getProfile(String token) {
        return repository.getProfile(token);
    }

    public LiveData<User> updateProfile(String token, User user) {
        return repository.updateProfile(token, user);
    }

    public LiveData<Boolean> changePassword(String token, PasswordRequest request) {
        return repository.changePassword(token, request);
    }
}
