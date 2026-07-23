package com.example.hostelcare.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.hostelcare.api.ApiService;
import com.example.hostelcare.api.RetrofitClient;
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

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OwnerRepository {
    private ApiService apiService;

    public OwnerRepository() {
        apiService = RetrofitClient.getApiService();
    }

    public LiveData<OwnerDashboardResponse> getDashboardData(String token) {
        MutableLiveData<OwnerDashboardResponse> data = new MutableLiveData<>();
        apiService.getOwnerDashboard("Bearer " + token).enqueue(new Callback<OwnerDashboardResponse>() {
            @Override
            public void onResponse(Call<OwnerDashboardResponse> call, Response<OwnerDashboardResponse> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<OwnerDashboardResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<List<Room>> getRooms(String token) {
        MutableLiveData<List<Room>> data = new MutableLiveData<>();
        apiService.getOwnerRooms("Bearer " + token).enqueue(new Callback<List<Room>>() {
            @Override
            public void onResponse(Call<List<Room>> call, Response<List<Room>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<Room>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Room> addRoom(String token, Room room) {
        MutableLiveData<Room> data = new MutableLiveData<>();
        apiService.addRoom("Bearer " + token, room).enqueue(new Callback<Room>() {
            @Override
            public void onResponse(Call<Room> call, Response<Room> response) {
                if (response.isSuccessful()) data.setValue(response.body());
                else data.setValue(null);
            }
            @Override
            public void onFailure(Call<Room> call, Throwable t) { data.setValue(null); }
        });
        return data;
    }

    public LiveData<List<Booking>> getBookings(String token) {
        MutableLiveData<List<Booking>> data = new MutableLiveData<>();
        apiService.getOwnerBookings("Bearer " + token).enqueue(new Callback<List<Booking>>() {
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

    public LiveData<Boolean> updateBookingStatus(String token, int id, String status) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        apiService.updateBookingStatus("Bearer " + token, id, status).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                data.setValue(response.isSuccessful());
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) { data.setValue(false); }
        });
        return data;
    }

    public LiveData<List<Complaint>> getComplaints(String token) {
        MutableLiveData<List<Complaint>> data = new MutableLiveData<>();
        apiService.getOwnerComplaints("Bearer " + token).enqueue(new Callback<List<Complaint>>() {
            @Override
            public void onResponse(Call<List<Complaint>> call, Response<List<Complaint>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<Complaint>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Boolean> updateComplaintStatus(String token, int id, String status) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        apiService.updateComplaintStatus("Bearer " + token, id, status).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                data.setValue(response.isSuccessful());
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) { data.setValue(false); }
        });
        return data;
    }

    public LiveData<List<Resident>> getResidents(String token) {
        MutableLiveData<List<Resident>> data = new MutableLiveData<>();
        apiService.getOwnerResidents("Bearer " + token).enqueue(new Callback<List<Resident>>() {
            @Override
            public void onResponse(Call<List<Resident>> call, Response<List<Resident>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<Resident>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<List<Notice>> getNotices(String token) {
        MutableLiveData<List<Notice>> data = new MutableLiveData<>();
        apiService.getOwnerNotices("Bearer " + token).enqueue(new Callback<List<Notice>>() {
            @Override
            public void onResponse(Call<List<Notice>> call, Response<List<Notice>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<Notice>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<List<Payment>> getPayments(String token) {
        MutableLiveData<List<Payment>> data = new MutableLiveData<>();
        apiService.getOwnerPayments("Bearer " + token).enqueue(new Callback<List<Payment>>() {
            @Override
            public void onResponse(Call<List<Payment>> call, Response<List<Payment>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<Payment>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<List<ChatThread>> getChatThreads(String token) {
        MutableLiveData<List<ChatThread>> data = new MutableLiveData<>();
        apiService.getChatThreads("Bearer " + token).enqueue(new Callback<List<ChatThread>>() {
            @Override
            public void onResponse(Call<List<ChatThread>> call, Response<List<ChatThread>> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<List<ChatThread>> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<User> getProfile(String token) {
        MutableLiveData<User> data = new MutableLiveData<>();
        apiService.getProfile("Bearer " + token).enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<User> updateProfile(String token, User user) {
        MutableLiveData<User> data = new MutableLiveData<>();
        apiService.updateProfile("Bearer " + token, user).enqueue(new Callback<User>() {
            @Override
            public void onResponse(Call<User> call, Response<User> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                } else {
                    data.setValue(null);
                }
            }

            @Override
            public void onFailure(Call<User> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public LiveData<Boolean> changePassword(String token, PasswordRequest request) {
        MutableLiveData<Boolean> data = new MutableLiveData<>();
        apiService.changePassword("Bearer " + token, request).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                data.setValue(response.isSuccessful());
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                data.setValue(false);
            }
        });
        return data;
    }
}
