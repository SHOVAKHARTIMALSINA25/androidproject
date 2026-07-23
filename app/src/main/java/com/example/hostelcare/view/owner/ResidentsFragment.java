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
import com.example.hostelcare.model.Resident;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.view.owner.adapter.ResidentAdapter;
import com.example.hostelcare.viewmodel.OwnerViewModel;

import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class ResidentsFragment extends Fragment {
    
    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    private RecyclerView rvResidents;
    private ProgressBar progressBar;
    private TextView tvNoData, tvTotalResidents, tvPaidResidents, tvDueResidents, tvResidentsDesc;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_residents, container, false);

        rvResidents = view.findViewById(R.id.rv_residents);
        progressBar = view.findViewById(R.id.pb_residents);
        tvNoData = view.findViewById(R.id.tv_no_residents);
        tvTotalResidents = view.findViewById(R.id.tv_total_residents_count);
        tvPaidResidents = view.findViewById(R.id.tv_paid_residents_count);
        tvDueResidents = view.findViewById(R.id.tv_due_residents_count);
        tvResidentsDesc = view.findViewById(R.id.tv_active_residents_desc);
        
        rvResidents.setLayoutManager(new LinearLayoutManager(getContext()));

        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);

        view.findViewById(R.id.btn_back).setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            }
        });

        loadResidents();

        return view;
    }

    private void loadResidents() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        progressBar.setVisibility(View.VISIBLE);
        rvResidents.setVisibility(View.GONE);
        tvNoData.setVisibility(View.GONE);

        viewModel.getResidents(token).observe(getViewLifecycleOwner(), residents -> {
            progressBar.setVisibility(View.GONE);
            if (residents != null && !residents.isEmpty()) {
                rvResidents.setVisibility(View.VISIBLE);
                ResidentAdapter adapter = new ResidentAdapter(residents);
                rvResidents.setAdapter(adapter);

                int total = residents.size();
                int paid = 0;
                int due = 0;
                for (Resident r : residents) {
                    if (r.isPaid()) paid++;
                    else due++;
                }
                tvTotalResidents.setText(String.valueOf(total));
                tvPaidResidents.setText(String.valueOf(paid));
                tvDueResidents.setText(String.valueOf(due));
                tvResidentsDesc.setText(total + " active residents");
            } else {
                tvNoData.setVisibility(View.VISIBLE);
                tvResidentsDesc.setText("No active residents");
            }
        });
    }
}