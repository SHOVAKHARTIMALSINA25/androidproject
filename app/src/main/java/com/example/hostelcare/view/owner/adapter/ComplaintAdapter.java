package com.example.hostelcare.view.owner.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.model.Complaint;

import java.util.List;

public class ComplaintAdapter extends RecyclerView.Adapter<ComplaintAdapter.ViewHolder> {

    private List<Complaint> complaints;

    public ComplaintAdapter(List<Complaint> complaints) {
        this.complaints = complaints;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_complaint, parent, false);
        return new ViewHolder(view);
    }

    public void updateList(List<Complaint> newList) {
        this.complaints = newList;
        notifyDataSetChanged();
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Complaint complaint = complaints.get(position);
        holder.tvTitle.setText(complaint.getTitle());
        holder.tvDesc.setText(complaint.getDescription());
        holder.tvStatus.setText(complaint.getStatus().toUpperCase());
        holder.tvUser.setText("By: " + complaint.getStudentName());
        holder.tvDate.setText(complaint.getCreatedAt());

        if (complaint.getStatus().equalsIgnoreCase("pending")) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending);
            holder.tvStatus.setTextColor(0xFFF87171); // Reddish
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_solved);
            holder.tvStatus.setTextColor(0xFF38BDF8); // Bluish
        }
    }

    @Override
    public int getItemCount() {
        return complaints != null ? complaints.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDesc, tvStatus, tvUser, tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_complaint_title);
            tvDesc = itemView.findViewById(R.id.tv_complaint_desc);
            tvStatus = itemView.findViewById(R.id.tv_complaint_status);
            tvUser = itemView.findViewById(R.id.tv_complaint_user);
            tvDate = itemView.findViewById(R.id.tv_complaint_date);
        }
    }
}