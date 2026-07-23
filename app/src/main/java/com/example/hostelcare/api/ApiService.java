package com.example.hostelcare.api;

import com.example.hostelcare.model.Booking;
import com.example.hostelcare.model.ChatThread;
import com.example.hostelcare.model.Complaint;
import com.example.hostelcare.model.Hostel;
import com.example.hostelcare.model.LoginRequest;
import com.example.hostelcare.model.LoginResponse;
import com.example.hostelcare.model.Notice;
import com.example.hostelcare.model.OwnerDashboardResponse;
import com.example.hostelcare.model.Payment;
import com.example.hostelcare.model.Resident;
import com.example.hostelcare.model.Room;
import com.example.hostelcare.model.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {
    @POST("login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET("owner/dashboard")
    Call<OwnerDashboardResponse> getOwnerDashboard(@Header("Authorization") String token);

    @GET("hostels")
    Call<List<Hostel>> getAllHostels(@Query("city") String city);

    @GET("hostels/{id}")
    Call<Hostel> getHostelDetails(@Path("id") int id);

    @GET("owner/rooms")
    Call<List<Room>> getOwnerRooms(@Header("Authorization") String token);

    @POST("owner/rooms")
    Call<Room> addRoom(@Header("Authorization") String token, @Body Room room);

    @POST("owner/rooms/{id}") // Using POST for update often in Laravel if multipart, but here standard PUT/POST
    Call<Room> updateRoom(@Header("Authorization") String token, @Path("id") int id, @Body Room room);

    @GET("owner/bookings")
    Call<List<Booking>> getOwnerBookings(@Header("Authorization") String token);

    @POST("owner/bookings/{id}/status")
    Call<Void> updateBookingStatus(@Header("Authorization") String token, @Path("id") int id, @Query("status") String status);

    @GET("owner/complaints")
    Call<List<Complaint>> getOwnerComplaints(@Header("Authorization") String token);

    @POST("owner/complaints/{id}/status")
    Call<Void> updateComplaintStatus(@Header("Authorization") String token, @Path("id") int id, @Query("status") String status);

    @GET("owner/residents")
    Call<List<Resident>> getOwnerResidents(@Header("Authorization") String token);

    @GET("owner/notices")
    Call<List<Notice>> getOwnerNotices(@Header("Authorization") String token);

    @POST("owner/notices")
    Call<Notice> createNotice(@Header("Authorization") String token, @Body Notice notice);

    @GET("owner/payments")
    Call<List<Payment>> getOwnerPayments(@Header("Authorization") String token);

    @GET("owner/chat-threads")
    Call<List<ChatThread>> getChatThreads(@Header("Authorization") String token);

    @GET("guest/bookings")
    Call<List<Booking>> getGuestBookings(@Header("Authorization") String token);

    @GET("owner/profile")
    Call<User> getProfile(@Header("Authorization") String token);

    @POST("owner/profile/update")
    Call<User> updateProfile(@Header("Authorization") String token, @Body User user);

    @POST("owner/change-password")
    Call<Void> changePassword(@Header("Authorization") String token, @Body com.example.hostelcare.model.PasswordRequest request);

    @GET("owner/dashboard")
    Call<DashboardResponse> getDashboard(
            @Header("Authorization") String token
    );
}