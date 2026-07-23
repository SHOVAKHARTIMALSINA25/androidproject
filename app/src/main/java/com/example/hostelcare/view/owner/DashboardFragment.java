package com.example.hostelcare.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.hostelcare.R;
import com.example.hostelcare.model.OwnerDashboardResponse;
import com.example.hostelcare.model.RecentActivity;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.viewmodel.OwnerViewModel;
import androidx.core.content.ContextCompat;

import java.util.List;

public class DashboardFragment extends Fragment {

    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    
    // Header
    private TextView tvHostelName, tvHostelAddress, tvHostelType, tvWelcome, tvOwnerPhone, tvOwnerEmail, tvGenderType, tvCityProvince;
    private ImageView ivHostelLogo;
    
    // Stats
    private TextView tvOccupancyPercentage, tvTotalRooms, tvOccupiedBeds, tvAvailableBeds, tvReservedRooms;
    private ProgressBar pbOccupancy;
    
    // Daily/Pending
    private TextView tvTodayCheckins, tvTodayCheckouts, tvPendingBookings, tvWalkinToday, tvPendingComplaints, tvUnreadMessages, tvNoticesCount;
    
    // Finance
    private TextView tvMonthlyRevenue, tvMonthlyExpenses, tvDuePayments;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);
        
        initViews(view);
        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);
        
        // Show session data first
        tvHostelName.setText(sessionManager.getHostelName());
        tvWelcome.setText("Welcome back, " + sessionManager.getUserName() + "!");
        tvOwnerEmail.setText("Email: " + sessionManager.getUserEmail());

        loadDashboardData();
        setupClickListeners(view);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadDashboardData();
    }

    private void initViews(View view) {
        // Header
        tvHostelName = view.findViewById(R.id.tv_hostel_name);
        tvHostelAddress = view.findViewById(R.id.tv_hostel_address);
        tvHostelType = view.findViewById(R.id.tv_hostel_type);
        tvOwnerPhone = view.findViewById(R.id.tv_owner_phone);
        tvOwnerEmail = view.findViewById(R.id.tv_owner_email);
        tvGenderType = view.findViewById(R.id.tv_gender_type);
        tvCityProvince = view.findViewById(R.id.tv_city_province);
        tvWelcome = view.findViewById(R.id.tv_welcome);
        ivHostelLogo = view.findViewById(R.id.iv_hostel_logo);

        // Occupancy
        tvOccupancyPercentage = view.findViewById(R.id.tv_occupancy_percentage);
        pbOccupancy = view.findViewById(R.id.pb_occupancy);
        tvTotalRooms = view.findViewById(R.id.tv_total_rooms);
        tvOccupiedBeds = view.findViewById(R.id.tv_occupied_beds);
        tvAvailableBeds = view.findViewById(R.id.tv_available_beds);
        tvReservedRooms = view.findViewById(R.id.tv_reserved_rooms);

        // Daily/Pending
        tvTodayCheckins = view.findViewById(R.id.tv_today_checkins);
        tvTodayCheckouts = view.findViewById(R.id.tv_today_checkouts);
        tvPendingBookings = view.findViewById(R.id.tv_pending_bookings);
        tvWalkinToday = view.findViewById(R.id.tv_walkin_today);
        tvPendingComplaints = view.findViewById(R.id.tv_pending_complaints);
        tvUnreadMessages = view.findViewById(R.id.tv_unread_messages);
        tvNoticesCount = view.findViewById(R.id.tv_notices_count);

        // Finance
        tvMonthlyRevenue = view.findViewById(R.id.tv_monthly_revenue);
        tvMonthlyExpenses = view.findViewById(R.id.tv_monthly_expenses);
        tvDuePayments = view.findViewById(R.id.tv_due_payments);
    }

    private void loadDashboardData() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        viewModel.getDashboardData(token).observe(getViewLifecycleOwner(), response -> {
            if (response != null) {
                updateUI(response);
            }
        });
    }

    private void updateUI(OwnerDashboardResponse data) {
        tvHostelName.setText(data.getHostelName() != null ? data.getHostelName() : sessionManager.getHostelName());
        tvHostelAddress.setText("📍 " + (data.getHostelAddress() != null ? data.getHostelAddress() : "N/A"));
        tvHostelType.setText(data.getHostelType() != null ? data.getHostelType() : "Hostel");
        tvGenderType.setText("Gender: " + (data.getGenderType() != null ? data.getGenderType() : "N/A"));
        tvCityProvince.setText((data.getCity() != null ? data.getCity() : "") + ", " + (data.getProvince() != null ? data.getProvince() : ""));
        tvOwnerPhone.setText("📞 " + (data.getOwnerPhone() != null ? data.getOwnerPhone() : "N/A"));
        tvOwnerEmail.setText("Email: " + (data.getOwnerEmail() != null ? data.getOwnerEmail() : sessionManager.getUserEmail()));
        tvWelcome.setText("Welcome back, " + (data.getOwnerName() != null ? data.getOwnerName() : sessionManager.getUserName()) + "!");
        
        /* 
        if (data.getHostelImage() != null && !data.getHostelImage().isEmpty()) {
            Glide.with(this).load(data.getHostelImage()).into(ivHostelLogo);
        }
        */

        tvOccupancyPercentage.setText(data.getOccupancyPercentage() + "%");
        pbOccupancy.setProgress(data.getOccupancyPercentage());
        tvTotalRooms.setText(String.valueOf(data.getTotalRooms()));
        tvOccupiedBeds.setText(String.valueOf(data.getOccupiedBeds()));
        tvAvailableBeds.setText(String.valueOf(data.getAvailableBeds()));
        tvReservedRooms.setText(String.valueOf(data.getReservedRooms()));

        tvTodayCheckins.setText(String.valueOf(data.getTodayCheckins()));
        tvTodayCheckouts.setText(String.valueOf(data.getTodayCheckouts()));
        tvPendingBookings.setText(String.valueOf(data.getPendingBookings()));
        tvWalkinToday.setText(String.valueOf(data.getWalkinGuestsToday()));
        tvPendingComplaints.setText(String.valueOf(data.getPendingComplaints()));
        tvUnreadMessages.setText(String.valueOf(data.getUnreadMessages()));
        tvNoticesCount.setText(String.valueOf(data.getNoticesCount()));

        tvMonthlyRevenue.setText(data.getMonthlyRevenue());
        tvMonthlyExpenses.setText(data.getMonthlyExpenses());
        tvDuePayments.setText(data.getDuePayments() != null ? data.getDuePayments() : data.getDueAmount());

        if (data.getRecentActivities() != null) {
            populateRecentActivity(data.getRecentActivities());
        }
    }

    private void populateRecentActivity(List<RecentActivity> activities) {
        LinearLayout llRecent = getView().findViewById(R.id.ll_recent_activity);
        if (llRecent == null) return;
        
        llRecent.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        if (activities.isEmpty()) {
            TextView tvNoData = new TextView(requireContext());
            tvNoData.setText("No recent activity");
            tvNoData.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary));
            tvNoData.setPadding(20, 20, 20, 20);
            llRecent.addView(tvNoData);
            return;
        }

        for (RecentActivity activity : activities) {
            View itemView = inflater.inflate(R.layout.item_recent_activity, llRecent, false);
            ((TextView)itemView.findViewById(R.id.tv_activity_text)).setText(activity.getActivity());
            ((TextView)itemView.findViewById(R.id.tv_activity_time)).setText(activity.getTime());
            llRecent.addView(itemView);
        }
    }

    private void setupClickListeners(View view) {
        view.findViewById(R.id.action_add_room).setOnClickListener(v -> {
            AddRoomDialogFragment dialog = new AddRoomDialogFragment();
            dialog.show(getParentFragmentManager(), "AddRoom");
        });
        view.findViewById(R.id.action_bookings).setOnClickListener(v -> navigateTo(new BookingsFragment()));
        view.findViewById(R.id.action_residents).setOnClickListener(v -> navigateTo(new ResidentsFragment()));
        view.findViewById(R.id.action_rooms).setOnClickListener(v -> navigateTo(new RoomsFragment()));
        view.findViewById(R.id.action_payments).setOnClickListener(v -> Toast.makeText(getContext(), "Payments coming soon", Toast.LENGTH_SHORT).show());
        view.findViewById(R.id.action_complaints).setOnClickListener(v -> navigateTo(new ComplaintsFragment()));
        view.findViewById(R.id.action_messages).setOnClickListener(v -> navigateTo(new ChatFragment()));
        view.findViewById(R.id.action_notices).setOnClickListener(v -> navigateTo(new NoticesFragment()));
        view.findViewById(R.id.action_profile).setOnClickListener(v -> navigateTo(new ProfileFragment()));
        
        view.findViewById(R.id.card_pending_bookings).setOnClickListener(v -> navigateTo(new BookingsFragment()));
        view.findViewById(R.id.card_pending_complaints).setOnClickListener(v -> navigateTo(new ComplaintsFragment()));
        view.findViewById(R.id.card_unread_messages).setOnClickListener(v -> navigateTo(new ChatFragment()));
        view.findViewById(R.id.card_walkin_today).setOnClickListener(v -> navigateTo(new WalkInFragment()));
        
        view.findViewById(R.id.btn_notifications).setOnClickListener(v -> navigateTo(new NoticesFragment()));
    }

    private void navigateTo(Fragment fragment) {
        getParentFragmentManager().beginTransaction()
                .replace(R.id.nav_host_fragment, fragment)
                .addToBackStack(null)
                .commit();
    }
}
