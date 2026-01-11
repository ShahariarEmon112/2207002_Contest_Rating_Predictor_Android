package com.contestpredictor.android.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.LeaderboardEntry;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying leaderboard entries
 */
public class LeaderboardEntryAdapter extends RecyclerView.Adapter<LeaderboardEntryAdapter.ViewHolder> {

    private List<LeaderboardEntry> entries = new ArrayList<>();

    public void setEntries(List<LeaderboardEntry> entries) {
        this.entries = entries != null ? entries : new ArrayList<>();
        notifyDataSetChanged();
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
        LeaderboardEntry entry = entries.get(position);
        holder.bind(entry);
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private TextView rankText;
        private TextView usernameText;
        private TextView solveCountText;
        private TextView penaltyText;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            rankText = itemView.findViewById(R.id.rankText);
            usernameText = itemView.findViewById(R.id.usernameText);
            solveCountText = itemView.findViewById(R.id.solveCountText);
            penaltyText = itemView.findViewById(R.id.penaltyText);
        }

        void bind(LeaderboardEntry entry) {
            rankText.setText("#" + entry.getRank());
            usernameText.setText(entry.getUsername());
            solveCountText.setText(entry.getSolveCount() + " solved");
            penaltyText.setText(entry.getTotalPenalty() + " penalty");

            // Highlight top 3
            if (entry.getRank() == 1) {
                rankText.setTextColor(Color.parseColor("#FFD700")); // Gold
                itemView.setBackgroundColor(Color.parseColor("#FFF8E1"));
            } else if (entry.getRank() == 2) {
                rankText.setTextColor(Color.parseColor("#C0C0C0")); // Silver
                itemView.setBackgroundColor(Color.parseColor("#ECEFF1"));
            } else if (entry.getRank() == 3) {
                rankText.setTextColor(Color.parseColor("#CD7F32")); // Bronze
                itemView.setBackgroundColor(Color.parseColor("#FBE9E7"));
            } else {
                rankText.setTextColor(Color.BLACK);
                itemView.setBackgroundColor(Color.WHITE);
            }
        }
    }
}
