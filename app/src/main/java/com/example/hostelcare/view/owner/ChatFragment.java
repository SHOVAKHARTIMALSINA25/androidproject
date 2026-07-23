package com.example.hostelcare.view.owner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hostelcare.R;
import com.example.hostelcare.model.ChatThread;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.view.owner.adapter.ChatAdapter;
import com.example.hostelcare.viewmodel.OwnerViewModel;

import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class ChatFragment extends Fragment {
    
    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    private RecyclerView rvUnread, rvAll;
    private ProgressBar progressBar;
    private TextView tvNoData;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chat, container, false);

        rvUnread = view.findViewById(R.id.rv_unread);
        rvAll = view.findViewById(R.id.rv_all_messages);
        progressBar = view.findViewById(R.id.pb_chat);
        tvNoData = view.findViewById(R.id.tv_no_chat);
        
        rvUnread.setLayoutManager(new LinearLayoutManager(getContext()));
        rvAll.setLayoutManager(new LinearLayoutManager(getContext()));

        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);

        view.findViewById(R.id.btn_back_chat).setOnClickListener(v -> {
            if (getParentFragmentManager().getBackStackEntryCount() > 0) {
                getParentFragmentManager().popBackStack();
            }
        });

        loadChats();

        return view;
    }

    private void loadChats() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        progressBar.setVisibility(View.VISIBLE);
        tvNoData.setVisibility(View.GONE);

        viewModel.getChatThreads(token).observe(getViewLifecycleOwner(), threads -> {
            progressBar.setVisibility(View.GONE);
            if (threads != null && !threads.isEmpty()) {
                List<ChatThread> unreadThreads = new ArrayList<>();
                for (ChatThread t : threads) {
                    if (t.getUnreadCount() > 0) unreadThreads.add(t);
                }

                if (unreadThreads.isEmpty()) {
                    if (getView() != null) {
                        getView().findViewById(R.id.tv_label_unread).setVisibility(View.GONE);
                    }
                    rvUnread.setVisibility(View.GONE);
                } else {
                    if (getView() != null) {
                        getView().findViewById(R.id.tv_label_unread).setVisibility(View.VISIBLE);
                    }
                    rvUnread.setVisibility(View.VISIBLE);
                    rvUnread.setAdapter(new ChatAdapter(unreadThreads, this::onThreadClick));
                }

                rvAll.setVisibility(View.VISIBLE);
                rvAll.setAdapter(new ChatAdapter(threads, this::onThreadClick));
            } else {
                tvNoData.setVisibility(View.VISIBLE);
                rvUnread.setVisibility(View.GONE);
                rvAll.setVisibility(View.GONE);
                if (getView() != null) {
                    getView().findViewById(R.id.tv_label_unread).setVisibility(View.GONE);
                    getView().findViewById(R.id.tv_label_all).setVisibility(View.GONE);
                }
            }
        });
    }

    private void onThreadClick(ChatThread thread) {
        Toast.makeText(getContext(), "Opening chat with " + thread.getName(), Toast.LENGTH_SHORT).show();
    }
}