package com.example.hostelcare.view.owner.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelcare.R;
import com.example.hostelcare.model.Booking;
import java.util.List;

public class OwnerBookingAdapter extends RecyclerView.Adapter<OwnerBookingAdapter.ViewHolder> {
    private List<Booking> bookings;
    private OnBookingActionListener listener;

    public interface OnBookingActionListener {
        void onAction(Booking booking, String status);
    }

    public OwnerBookingAdapter(List<Booking> bookings, OnBookingActionListener listener) {
        this.bookings = bookings;
        this.listener = listener;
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
        
        holder.tvGuestName.setText(booking.getGuestName() != null ? booking.getGuestName() : "Unknown Guest");
        holder.tvRoomInfo.setText("Room: " + (booking.getRoomNumber() != null ? booking.getRoomNumber() : "TBD"));
        holder.tvStatus.setText(booking.getStatus());
        holder.tvDate.setText("📅 " + booking.getDate());
        holder.tvPrice.setText(String.format("%,.0f", (double)booking.getPrice()));

        // Status coloring
        if ("Accepted".equalsIgnoreCase(booking.getStatus()) || "Approved".equalsIgnoreCase(booking.getStatus())) {
            holder.tvStatus.setTextColor(0xFF059669);
            holder.btnAccept.setVisibility(View.GONE);
            holder.btnReject.setVisibility(View.VISIBLE);
        } else if ("Pending".equalsIgnoreCase(booking.getStatus())) {
            holder.tvStatus.setTextColor(0xFFD97706);
            holder.btnAccept.setVisibility(View.VISIBLE);
            holder.btnReject.setVisibility(View.VISIBLE);
        } else if ("Rejected".equalsIgnoreCase(booking.getStatus())) {
            holder.tvStatus.setTextColor(0xFFDC2626);
            holder.btnAccept.setVisibility(View.VISIBLE);
            holder.btnReject.setVisibility(View.GONE);
        }

        holder.llActions.setVisibility(View.VISIBLE);
        
        holder.btnAccept.setOnClickListener(v -> listener.onAction(booking, "Accepted"));
        holder.btnReject.setOnClickListener(v -> listener.onAction(booking, "Rejected"));
        holder.btnCheckIn.setOnClickListener(v -> listener.onAction(booking, "Checked In"));
        holder.btnCheckOut.setOnClickListener(v -> listener.onAction(booking, "Checked Out"));
    }

    @Override
    public int getItemCount() {
        return bookings != null ? bookings.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvGuestName, tvRoomInfo, tvStatus, tvDate, tvPrice;
        View llActions, btnAccept, btnReject, btnCheckIn, btnCheckOut;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvGuestName = itemView.findViewById(R.id.tvBookingHostelName);
            tvRoomInfo = itemView.findViewById(R.id.tvBookingLocation);
            tvStatus = itemView.findViewById(R.id.tvBookingStatus);
            tvDate = itemView.findViewById(R.id.tvBookingDate);
            tvPrice = itemView.findViewById(R.id.tvBookingPrice);
            llActions = itemView.findViewById(R.id.ll_owner_actions);
            btnAccept = itemView.findViewById(R.id.btn_accept);
            btnReject = itemView.findViewById(R.id.btn_reject);
            btnCheckIn = itemView.findViewById(R.id.btn_check_in);
            btnCheckOut = itemView.findViewById(R.id.btn_check_out);
        }
    }
}
