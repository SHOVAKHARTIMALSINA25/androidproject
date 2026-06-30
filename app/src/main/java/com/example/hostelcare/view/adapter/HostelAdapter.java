package com.example.hostelcare.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelcare.R;
import com.example.hostelcare.model.Hostel;
import java.util.List;

public class HostelAdapter extends RecyclerView.Adapter<HostelAdapter.ViewHolder> {
    private List<Hostel> hostels;
    private OnHostelClickListener listener;

    public interface OnHostelClickListener {
        void onHostelClick(Hostel hostel);
    }

    public HostelAdapter(List<Hostel> hostels, OnHostelClickListener listener) {
        this.hostels = hostels;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hostel_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Hostel hostel = hostels.get(position);
        holder.tvName.setText(hostel.getName());
        holder.tvLocation.setText("📍 " + hostel.getLocation());
        holder.tvRating.setText(hostel.getRating() + " (" + hostel.getReviews() + ")");
        holder.tvPrice.setText(String.format("%,d", hostel.getPrice()));
        holder.tvAvailable.setText(hostel.getAvailableRooms() + " rooms");
        holder.tvTag.setText(hostel.getTag());
        holder.tvGender.setText(hostel.getGender());
        holder.tvPower.setText(hostel.getPowerInfo());
        holder.tvWater.setText(hostel.getWaterInfo());
        holder.tvWifi.setText(hostel.getWifiInfo());

        if (hostel.isVerified()) {
            holder.llVerified.setVisibility(View.VISIBLE);
        } else {
            holder.llVerified.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onHostelClick(hostel);
            }
        });
        
        if (holder.btnDetails != null) {
            holder.btnDetails.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onHostelClick(hostel);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return hostels.size();
    }

    public void updateList(List<Hostel> newList) {
        this.hostels = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation, tvRating, tvPrice, tvAvailable, tvTag, tvGender;
        TextView tvPower, tvWater, tvWifi, btnDetails;
        View llVerified;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvAvailable = itemView.findViewById(R.id.tvAvailableRooms);
            tvTag = itemView.findViewById(R.id.tvTag);
            tvGender = itemView.findViewById(R.id.tvGender);
            tvPower = itemView.findViewById(R.id.tvPower);
            tvWater = itemView.findViewById(R.id.tvWater);
            tvWifi = itemView.findViewById(R.id.tvWifi);
            btnDetails = itemView.findViewById(R.id.btnDetails);
            llVerified = itemView.findViewById(R.id.llVerified);
        }
    }
}