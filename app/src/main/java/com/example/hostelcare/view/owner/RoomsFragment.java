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
import com.example.hostelcare.model.Room;
import com.example.hostelcare.view.owner.adapter.RoomAdapter;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.viewmodel.OwnerViewModel;

import java.util.ArrayList;
import java.util.List;

import android.widget.ProgressBar;
import android.widget.TextView;

public class RoomsFragment extends Fragment {
    
    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    private RecyclerView rvRooms;
    private RoomAdapter adapter;
    private ProgressBar progressBar;
    private View layoutNoData;
    private TextView tvNoData, tvTotalRooms, tvVacantRooms, tvBusyRooms, tvRepairRooms, tvRoomsDesc;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rooms, container, false);

        rvRooms = view.findViewById(R.id.rv_rooms);
        progressBar = view.findViewById(R.id.pb_rooms);
        layoutNoData = view.findViewById(R.id.tv_no_rooms_container);
        tvNoData = view.findViewById(R.id.tv_no_rooms);
        tvTotalRooms = view.findViewById(R.id.tv_total_rooms_count);
        tvVacantRooms = view.findViewById(R.id.tv_vacant_rooms_count);
        tvBusyRooms = view.findViewById(R.id.tv_busy_rooms_count);
        tvRepairRooms = view.findViewById(R.id.tv_repair_rooms_count);
        tvRoomsDesc = view.findViewById(R.id.tv_available_rooms_desc);

        rvRooms.setLayoutManager(new LinearLayoutManager(getContext()));

        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);

        view.findViewById(R.id.btn_back_rooms).setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            }
        });

        view.findViewById(R.id.fab_add_room).setOnClickListener(v -> {
            AddRoomDialogFragment dialog = new AddRoomDialogFragment();
            dialog.setTargetFragment(this, 0);
            dialog.show(getParentFragmentManager(), "AddRoom");
        });

        loadRooms();

        return view;
    }

    public void loadRooms() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        progressBar.setVisibility(View.VISIBLE);
        rvRooms.setVisibility(View.GONE);
        if (layoutNoData != null) layoutNoData.setVisibility(View.GONE);

        viewModel.getRooms(token).observe(getViewLifecycleOwner(), rooms -> {
            progressBar.setVisibility(View.GONE);
            if (rooms != null && !rooms.isEmpty()) {
                rvRooms.setVisibility(View.VISIBLE);
                adapter = new RoomAdapter(rooms);
                rvRooms.setAdapter(adapter);
                
                int total = rooms.size();
                int vacant = 0;
                int busy = 0;
                for (Room r : rooms) {
                    if (r.getOccupiedBeds() < r.getTotalCapacity()) vacant++;
                    else busy++;
                }
                tvTotalRooms.setText(String.valueOf(total));
                tvVacantRooms.setText(String.valueOf(vacant));
                tvBusyRooms.setText(String.valueOf(busy));
                tvRepairRooms.setText("0"); // API doesn't provide repair status yet
                tvRoomsDesc.setText(vacant + " rooms available");
            } else {
                if (layoutNoData != null) layoutNoData.setVisibility(View.VISIBLE);
                tvRoomsDesc.setText("No rooms available");
            }
        });
    }
}