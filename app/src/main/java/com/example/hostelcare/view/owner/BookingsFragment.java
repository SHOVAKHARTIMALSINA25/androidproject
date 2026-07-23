package com.example.hostelcare.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.model.Booking;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.view.owner.adapter.OwnerBookingAdapter;
import com.example.hostelcare.viewmodel.OwnerViewModel;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class BookingsFragment extends Fragment {

    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    private RecyclerView rvBookings;
    private OwnerBookingAdapter adapter;
    private ProgressBar progressBar;
    private TextView tvNoData, tvBookingDesc;
    private List<Booking> allBookings = new ArrayList<>();
    private TabLayout tabLayout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookings, container, false);

        rvBookings = view.findViewById(R.id.rv_bookings);
        progressBar = view.findViewById(R.id.pb_bookings);
        tvNoData = view.findViewById(R.id.tv_no_bookings);
        tvBookingDesc = view.findViewById(R.id.tv_booking_desc);
        tabLayout = view.findViewById(R.id.tabs_booking);
        
        rvBookings.setLayoutManager(new LinearLayoutManager(getContext()));

        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);

        view.findViewById(R.id.btn_back_booking).setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            }
        });

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                filterBookings(tab.getPosition());
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        loadBookings();

        return view;
    }

    private void loadBookings() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        progressBar.setVisibility(View.VISIBLE);
        rvBookings.setVisibility(View.GONE);
        tvNoData.setVisibility(View.GONE);

        viewModel.getBookings(token).observe(getViewLifecycleOwner(), bookings -> {
            progressBar.setVisibility(View.GONE);
            if (bookings != null) {
                allBookings = bookings;
                filterBookings(tabLayout.getSelectedTabPosition());
                
                int pending = 0;
                for (Booking b : bookings) {
                    if ("Pending".equalsIgnoreCase(b.getStatus())) pending++;
                }
                tvBookingDesc.setText(pending + " pending approval");
            } else {
                tvNoData.setVisibility(View.VISIBLE);
                tvBookingDesc.setText("0 pending approval");
            }
        });
    }

    private void filterBookings(int position) {
        String status;
        switch (position) {
            case 0: status = "Pending"; break;
            case 1: status = "Approved"; break;
            case 2: status = "Rejected"; break;
            default: status = "Pending";
        }

        List<Booking> filtered = new ArrayList<>();
        for (Booking b : allBookings) {
            if (status.equalsIgnoreCase(b.getStatus()) || (status.equals("Approved") && "Accepted".equalsIgnoreCase(b.getStatus()))) {
                filtered.add(b);
            }
        }

        if (filtered.isEmpty()) {
            rvBookings.setVisibility(View.GONE);
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            rvBookings.setVisibility(View.VISIBLE);
            tvNoData.setVisibility(View.GONE);
            adapter = new OwnerBookingAdapter(filtered, (booking, newStatus) -> {
                updateStatus(booking.getId(), newStatus);
            });
            rvBookings.setAdapter(adapter);
        }
    }

    private void updateStatus(int bookingId, String status) {
        String token = sessionManager.getAuthToken();
        progressBar.setVisibility(View.VISIBLE);
        viewModel.updateBookingStatus(token, bookingId, status).observe(getViewLifecycleOwner(), success -> {
            progressBar.setVisibility(View.GONE);
            if (success) {
                Toast.makeText(getContext(), "Status updated to " + status, Toast.LENGTH_SHORT).show();
                loadBookings(); // Refresh
            } else {
                Toast.makeText(getContext(), "Failed to update status", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
