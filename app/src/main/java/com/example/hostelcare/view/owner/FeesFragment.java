package com.example.hostelcare.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.model.Payment;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.view.owner.adapter.FeeAdapter;
import com.example.hostelcare.viewmodel.OwnerViewModel;

import com.google.android.material.tabs.TabLayout;

import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class FeesFragment extends Fragment {
    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    private List<Payment> allRecords = new ArrayList<>();
    private FeeAdapter adapter;
    private ProgressBar progressBar;
    private TextView tvNoData;
    private RecyclerView rvFees;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_fees, container, false);

        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);

        progressBar = view.findViewById(R.id.pb_fees);
        tvNoData = view.findViewById(R.id.tv_no_fees);
        rvFees = view.findViewById(R.id.rv_fees);

        view.findViewById(R.id.btn_back_fees).setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            }
        });

        rvFees.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new FeeAdapter(new ArrayList<>(), (record, position) -> {
            // Logic to mark as paid via API
            Toast.makeText(getContext(), "Confirmation feature coming soon", Toast.LENGTH_SHORT).show();
        });
        rvFees.setAdapter(adapter);

        TabLayout tabs = view.findViewById(R.id.tabs_fees);
        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                filterFees(tab.getPosition());
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        loadFees();

        return view;
    }

    private void loadFees() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        progressBar.setVisibility(View.VISIBLE);
        rvFees.setVisibility(View.GONE);
        tvNoData.setVisibility(View.GONE);

        viewModel.getPayments(token).observe(getViewLifecycleOwner(), payments -> {
            progressBar.setVisibility(View.GONE);
            if (payments != null) {
                allRecords = payments;
                filterFees(((TabLayout)getView().findViewById(R.id.tabs_fees)).getSelectedTabPosition());
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        });
    }

    private void filterFees(int position) {
        List<Payment> filteredList = new ArrayList<>();
        for (Payment r : allRecords) {
            if (position == 0) { // All
                filteredList.add(r);
            } else if (position == 1 && r.getStatus().equalsIgnoreCase("Paid")) { // Paid
                filteredList.add(r);
            } else if (position == 2 && r.getStatus().equalsIgnoreCase("Unpaid")) { // Unpaid
                filteredList.add(r);
            } else if (position == 3 && r.getStatus().equalsIgnoreCase("Overdue")) { // Overdue
                filteredList.add(r);
            }
        }
        
        if (filteredList.isEmpty()) {
            rvFees.setVisibility(View.GONE);
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            rvFees.setVisibility(View.VISIBLE);
            tvNoData.setVisibility(View.GONE);
            adapter.updateList(filteredList);
        }
    }
}