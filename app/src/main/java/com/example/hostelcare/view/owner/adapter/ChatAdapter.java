package com.example.hostelcare.view.owner.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.model.ChatThread;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ViewHolder> {

    private List<ChatThread> threads;

    private OnChatClickListener listener;

    public interface OnChatClickListener {
        void onChatClick(ChatThread thread);
    }

    public ChatAdapter(List<ChatThread> threads, OnChatClickListener listener) {
        this.threads = threads;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ChatThread thread = threads.get(position);
        holder.tvName.setText(thread.getName());
        holder.tvPreview.setText(thread.getLastMessage());
        holder.tvTime.setText(thread.getLastMessageTime());
        holder.tvRoom.setText(thread.getRoomNumber());
        
        if (thread.getUnreadCount() > 0) {
            holder.tvUnreadCount.setVisibility(View.VISIBLE);
            holder.tvUnreadCount.setText(String.valueOf(thread.getUnreadCount()));
        } else {
            holder.tvUnreadCount.setVisibility(View.GONE);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onChatClick(thread);
        });
    }

    @Override
    public int getItemCount() {
        return threads != null ? threads.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPreview, tvTime, tvRoom, tvUnreadCount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name_msg);
            tvPreview = itemView.findViewById(R.id.tv_preview_msg);
            tvTime = itemView.findViewById(R.id.tv_time_msg);
            tvRoom = itemView.findViewById(R.id.tv_room_msg);
            tvUnreadCount = itemView.findViewById(R.id.tv_unread_count);
        }
    }

    public void updateData(List<ChatThread> newThreads) {
        this.threads = newThreads;
        notifyDataSetChanged();
    }
}