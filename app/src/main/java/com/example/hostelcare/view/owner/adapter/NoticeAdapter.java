package com.example.hostelcare.view.owner.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.model.Notice;

import java.util.List;

public class NoticeAdapter extends RecyclerView.Adapter<NoticeAdapter.ViewHolder> {

    private List<Notice> notices;

    public NoticeAdapter(List<Notice> notices) {
        this.notices = notices;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notice, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Notice notice = notices.get(position);
        holder.tvTitle.setText(notice.getTitle());
        holder.tvContent.setText(notice.getContent());
        holder.tvType.setText(notice.getType());
        
        // Color coding based on type
        if ("URGENT".equalsIgnoreCase(notice.getType())) {
            holder.tvType.setTextColor(0xFFDC2626); // Red
        } else if ("IMPORTANT".equalsIgnoreCase(notice.getType())) {
            holder.tvType.setTextColor(0xFFD97706); // Orange
        } else {
            holder.tvType.setTextColor(0xFF2563EB); // Blue
        }
    }

    @Override
    public int getItemCount() {
        return notices != null ? notices.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent, tvType;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_notice_title);
            tvContent = itemView.findViewById(R.id.tv_notice_content);
            tvType = itemView.findViewById(R.id.tv_notice_type);
        }
    }
}