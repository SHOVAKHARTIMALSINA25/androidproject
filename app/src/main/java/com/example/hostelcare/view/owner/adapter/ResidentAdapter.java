package com.example.hostelcare.view.owner.adapter;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.hostelcare.R;
import com.example.hostelcare.model.Resident;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ResidentAdapter extends RecyclerView.Adapter<ResidentAdapter.ViewHolder> {

    private List<Resident> residents;

    public ResidentAdapter(List<Resident> residents) {
        this.residents = residents;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_resident, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Resident resident = residents.get(position);
        holder.tvName.setText(resident.getName());
        holder.tvCollege.setText(resident.getCollege());
        holder.tvRoom.setText(resident.getRoomNumber());
        holder.tvPhone.setText(resident.getPhone());
        holder.tvCheckout.setText("Out: " + resident.getCheckoutDate());
        holder.tvStatus.setText(resident.isPaid() ? "✓ Paid" : "⚠ Due");
        holder.tvStatus.setTextColor(resident.isPaid() ? 0xFF059669 : 0xFFDC2626);

        holder.tvPhone.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + resident.getPhone()));
            v.getContext().startActivity(intent);
        });

        holder.itemView.findViewById(R.id.btn_message).setOnClickListener(v -> {
            Toast.makeText(v.getContext(), "Opening Chat with " + resident.getName(), Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return residents != null ? residents.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCollege, tvRoom, tvPhone, tvCheckout, tvStatus;
        View btnMessage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvCollege = itemView.findViewById(R.id.tv_college);
            tvRoom = itemView.findViewById(R.id.tv_room);
            tvPhone = itemView.findViewById(R.id.tv_phone);
            tvCheckout = itemView.findViewById(R.id.tv_checkout);
            tvStatus = itemView.findViewById(R.id.tv_status);
            btnMessage = itemView.findViewById(R.id.btn_message);
        }
    }
}