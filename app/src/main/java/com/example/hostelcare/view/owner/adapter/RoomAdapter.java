package com.example.hostelcare.view.owner.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.model.Room;

import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.ViewHolder> {

    private List<Room> rooms;

    public RoomAdapter(List<Room> rooms) {
        this.rooms = rooms;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Room room = rooms.get(position);
        holder.tvRoomNumber.setText("Room " + room.getRoomNumber());
        holder.tvDetails.setText(room.getType());
        holder.tvOccupancy.setText(room.getOccupiedBeds() + "/" + room.getTotalCapacity() + " Occupied");
        holder.tvRent.setText("NPR " + room.getPrice());
        holder.tvBeds.setText(room.getTotalCapacity() + " beds");
        holder.tvStatus.setText(room.getOccupiedBeds() < room.getTotalCapacity() ? "Vacant" : "Full");
        
        holder.btnView.setOnClickListener(v -> {
            // View room logic
        });
        holder.btnEdit.setOnClickListener(v -> {
            // Edit room logic
        });
        holder.btnDelete.setOnClickListener(v -> {
            // Delete room logic
        });
        holder.btnAddBed.setOnClickListener(v -> {
            // Add bed logic
        });
    }

    @Override
    public int getItemCount() {
        return rooms != null ? rooms.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoomNumber, tvDetails, tvOccupancy, tvRent, tvBeds, tvStatus, tvResidents;
        View btnView, btnEdit, btnDelete, btnAddBed;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoomNumber = itemView.findViewById(R.id.tv_room_number);
            tvDetails = itemView.findViewById(R.id.tv_room_details);
            tvOccupancy = itemView.findViewById(R.id.tv_occupancy);
            tvRent = itemView.findViewById(R.id.tv_rent);
            tvBeds = itemView.findViewById(R.id.tv_beds);
            tvStatus = itemView.findViewById(R.id.tv_room_status);
            tvResidents = itemView.findViewById(R.id.tv_residents_in_room);
            
            btnView = itemView.findViewById(R.id.btn_view_room);
            btnEdit = itemView.findViewById(R.id.btn_edit_room);
            btnDelete = itemView.findViewById(R.id.btn_delete_room);
            btnAddBed = itemView.findViewById(R.id.btn_add_bed);
        }
    }
}