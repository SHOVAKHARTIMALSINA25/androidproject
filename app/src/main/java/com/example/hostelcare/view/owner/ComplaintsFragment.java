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
import com.example.hostelcare.view.owner.adapter.ComplaintAdapter;
import com.example.hostelcare.model.Complaint;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.viewmodel.OwnerViewModel;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

import android.widget.ProgressBar;
import android.widget.TextView;

public class ComplaintsFragment extends Fragment {

    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    private List<Complaint> allComplaints = new ArrayList<>();
    private ComplaintAdapter adapter;
    private ProgressBar progressBar;
    private TextView tvNoData;
    private RecyclerView rv;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_complaints, container, false);

        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);

        progressBar = view.findViewById(R.id.pb_complaints);
        tvNoData = view.findViewById(R.id.tv_no_complaints);
        rv = view.findViewById(R.id.rv_complaints);

        view.findViewById(R.id.btn_back_complaints).setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            }
        });

        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        
        adapter = new ComplaintAdapter(new ArrayList<>());
        rv.setAdapter(adapter);

        TabLayout tabs = view.findViewById(R.id.tabs_complaints);
        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                filterComplaints(tab.getPosition());
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        loadComplaints();

        return view;
    }

    private void loadComplaints() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        progressBar.setVisibility(View.VISIBLE);
        rv.setVisibility(View.GONE);
        tvNoData.setVisibility(View.GONE);

        viewModel.getComplaints(token).observe(getViewLifecycleOwner(), complaints -> {
            progressBar.setVisibility(View.GONE);
            if (complaints != null) {
                allComplaints = complaints;
                filterComplaints(0); // Show pending by default
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        });
    }

    private void filterComplaints(int position) {
        String filterStatus = (position == 0) ? "pending" : "solved";
        List<Complaint> filteredList = new ArrayList<>();
        for (Complaint c : allComplaints) {
            if (c.getStatus().equalsIgnoreCase(filterStatus)) {
                filteredList.add(c);
            }
        }
        
        if (filteredList.isEmpty()) {
            rv.setVisibility(View.GONE);
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            rv.setVisibility(View.VISIBLE);
            tvNoData.setVisibility(View.GONE);
            adapter.updateList(filteredList);
        }
    }
}
