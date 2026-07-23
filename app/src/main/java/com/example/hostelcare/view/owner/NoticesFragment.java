package com.example.hostelcare.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.view.owner.adapter.NoticeAdapter;
import com.example.hostelcare.viewmodel.OwnerViewModel;

import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class NoticesFragment extends Fragment {
    
    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    private RecyclerView rvNotices;
    private ProgressBar progressBar;
    private TextView tvNoData;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notices, container, false);

        rvNotices = view.findViewById(R.id.rv_notices);
        progressBar = view.findViewById(R.id.pb_notices);
        tvNoData = view.findViewById(R.id.tv_no_notices);
        
        rvNotices.setLayoutManager(new LinearLayoutManager(getContext()));

        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);

        loadNotices();

        return view;
    }

    private void loadNotices() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        progressBar.setVisibility(View.VISIBLE);
        rvNotices.setVisibility(View.GONE);
        tvNoData.setVisibility(View.GONE);

        viewModel.getNotices(token).observe(getViewLifecycleOwner(), notices -> {
            progressBar.setVisibility(View.GONE);
            if (notices != null && !notices.isEmpty()) {
                rvNotices.setVisibility(View.VISIBLE);
                NoticeAdapter adapter = new NoticeAdapter(notices);
                rvNotices.setAdapter(adapter);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        });
    }
}