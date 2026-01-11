package com.contestpredictor.android.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.LeaderboardEntry;

import java.util.List;

public class LeaderboardEntryAdapter extends RecyclerView.Adapter<LeaderboardEntryAdapter.ViewHolder> {

    private List<LeaderboardEntry> entries;
    private OnEntryClickListener clickListener;
    private OnEntryDeleteListener deleteListener;

    public interface OnEntryClickListener {
        void onEntryClick(LeaderboardEntry entry);
    }

    public interface OnEntryDeleteListener {
        void onEntryDelete(LeaderboardEntry entry);
    }

    public LeaderboardEntryAdapter(List<LeaderboardEntry> entries,
                                   OnEntryClickListener clickListener,
                                   OnEntryDeleteListener deleteListener) {
        this.entries = entries;
        this.clickListener = clickListener;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_leaderboard_entry, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(entries.get(position), clickListener, deleteListener);
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView rankText, usernameText, solveCountText, penaltyText;
        ImageButton editButton, deleteButton;

        ViewHolder(View itemView) {
            super(itemView);
            rankText = itemView.findViewById(R.id.rankText);
            usernameText = itemView.findViewById(R.id.usernameText);
            solveCountText = itemView.findViewById(R.id.solveCountText);
            penaltyText = itemView.findViewById(R.id.penaltyText);
            editButton = itemView.findViewById(R.id.editButton);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }

        void bind(LeaderboardEntry entry, OnEntryClickListener clickListener,
                 OnEntryDeleteListener deleteListener) {
            rankText.setText("#" + entry.getRank());
            usernameText.setText(entry.getUsername());
            solveCountText.setText("Solved: " + entry.getSolveCount());
            penaltyText.setText("Penalty: " + entry.getTotalPenalty());

            itemView.setOnClickListener(v -> {
                if (clickListener != null) clickListener.onEntryClick(entry);
            });
            editButton.setOnClickListener(v -> {
                if (clickListener != null) clickListener.onEntryClick(entry);
            });
            deleteButton.setOnClickListener(v -> {
                if (deleteListener != null) deleteListener.onEntryDelete(entry);
            });
        }
    }
}
