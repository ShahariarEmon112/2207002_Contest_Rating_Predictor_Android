package com.contestpredictor.android.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;

import java.util.ArrayList;
import java.util.List;

public class RegisteredUsersAdapter extends RecyclerView.Adapter<RegisteredUsersAdapter.ViewHolder> {

    public interface OnUserClickListener {
        void onUserClick(String username);
    }

    private final List<String> usernames = new ArrayList<>();
    private final OnUserClickListener listener;

    public RegisteredUsersAdapter(OnUserClickListener listener) {
        this.listener = listener;
    }

    public void setUsers(List<String> users) {
        usernames.clear();
        if (users != null) {
            usernames.addAll(users);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registered_user, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String username = usernames.get(position);
        holder.usernameText.setText(username);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onUserClick(username);
        });
    }

    @Override
    public int getItemCount() {
        return usernames.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView usernameText;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            usernameText = itemView.findViewById(R.id.usernameText);
        }
    }
}
