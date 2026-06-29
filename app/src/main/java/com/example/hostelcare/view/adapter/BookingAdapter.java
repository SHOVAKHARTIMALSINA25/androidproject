package com.example.hostelcare.view.adapter;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelcare.R;
import com.example.hostelcare.model.Booking;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {
    private List<Booking> bookings;

    public BookingAdapter(List<Booking> bookings) {
        this.bookings = bookings;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookings.get(position);
        holder.tvName.setText(booking.getHostelName());
        holder.tvLocation.setText("📍 " + booking.getLocation());
        holder.tvStatus.setText(booking.getStatus());
        holder.tvDate.setText("📅 " + booking.getDate());
        holder.tvPrice.setText(String.format("%,d", booking.getPrice()));

        // Status coloring
        if (booking.getStatus().equalsIgnoreCase("Approved")) {
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_approved));
            holder.btnComplain.setVisibility(View.VISIBLE);
        } else {
            holder.btnComplain.setVisibility(View.GONE);
            if (booking.getStatus().equalsIgnoreCase("Pending")) {
                holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_pending));
            } else if (booking.getStatus().equalsIgnoreCase("Rejected")) {
                holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_rejected));
            }
        }

        holder.btnComplain.setOnClickListener(v -> {
            Toast.makeText(holder.itemView.getContext(), "Complaint feature for " + booking.getHostelName() + " opening...", Toast.LENGTH_SHORT).show();
        });

        if (booking.getMessage() != null && !booking.getMessage().isEmpty()) {
            holder.tvMessage.setVisibility(View.VISIBLE);
            holder.tvMessage.setText(booking.getMessage());
        } else {
            holder.tvMessage.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return bookings.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation, tvStatus, tvDate, tvPrice, tvMessage, btnComplain;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvBookingHostelName);
            tvLocation = itemView.findViewById(R.id.tvBookingLocation);
            tvStatus = itemView.findViewById(R.id.tvBookingStatus);
            tvDate = itemView.findViewById(R.id.tvBookingDate);
            tvPrice = itemView.findViewById(R.id.tvBookingPrice);
            tvMessage = itemView.findViewById(R.id.tvBookingMessage);
            btnComplain = itemView.findViewById(R.id.btnComplain);
        }
    }
}