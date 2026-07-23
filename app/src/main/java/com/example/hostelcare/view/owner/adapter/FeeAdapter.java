package com.example.hostelcare.view.owner.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.model.Payment;

import java.util.List;

public class FeeAdapter extends RecyclerView.Adapter<FeeAdapter.ViewHolder> {

    private List<Payment> payments;

    private OnFeeClickListener listener;

    public interface OnFeeClickListener {
        void onMarkAsPaid(Payment record, int position);
    }

    public FeeAdapter(List<Payment> payments, OnFeeClickListener listener) {
        this.payments = payments;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_fee, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Payment record = payments.get(position);
        holder.tvName.setText(record.getResidentName());
        holder.tvRoomDate.setText(record.getPaymentDate());
        holder.tvAmount.setText("NPR " + record.getAmount());
        holder.tvPaymentInfo.setText(record.getMethod());
        holder.tvStatusTag.setText(record.getStatus());
        
        if ("Paid".equalsIgnoreCase(record.getStatus())) {
            holder.tvStatusTag.setBackgroundResource(R.drawable.bg_status_solved);
            holder.tvStatusTag.setTextColor(0xFF38BDF8);
            holder.btnMarkPaid.setVisibility(View.GONE);
        } else {
            holder.tvStatusTag.setBackgroundResource(R.drawable.bg_status_pending);
            holder.tvStatusTag.setTextColor(0xFFF87171);
            holder.btnMarkPaid.setVisibility(View.VISIBLE);
        }

        holder.btnMarkPaid.setOnClickListener(v -> {
            if (listener != null) listener.onMarkAsPaid(record, position);
        });
    }

    public void updateList(List<Payment> newList) {
        this.payments = newList;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return payments != null ? payments.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRoomDate, tvAmount, tvPaymentInfo, tvStatusTag;
        View btnMarkPaid;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name_fee);
            tvRoomDate = itemView.findViewById(R.id.tv_room_date_fee);
            tvAmount = itemView.findViewById(R.id.tv_amount_fee);
            tvPaymentInfo = itemView.findViewById(R.id.tv_payment_info);
            tvStatusTag = itemView.findViewById(R.id.tv_fee_status_tag);
            btnMarkPaid = itemView.findViewById(R.id.btn_mark_paid);
        }
    }
}