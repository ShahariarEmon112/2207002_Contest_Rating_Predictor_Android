package com.contestpredictor.android.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.CombinedLeaderboardEntry;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter for displaying combined leaderboard entries
 */
public class CombinedLeaderboardAdapter extends RecyclerView.Adapter<CombinedLeaderboardAdapter.ViewHolder> {

    private List<CombinedLeaderboardEntry> entries = new ArrayList<>();

    public void setEntries(List<CombinedLeaderboardEntry> entries) {
        this.entries = entries != null ? entries : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_combined_leaderboard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CombinedLeaderboardEntry entry = entries.get(position);
        holder.bind(entry);
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private TextView rankText;
        private TextView usernameText;
        private TextView totalSolvesText;
        private TextView totalPenaltyText;
        private TextView contestsText;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            rankText = itemView.findViewById(R.id.rankText);
            usernameText = itemView.findViewById(R.id.usernameText);
            totalSolvesText = itemView.findViewById(R.id.totalSolvesText);
            totalPenaltyText = itemView.findViewById(R.id.totalPenaltyText);
            contestsText = itemView.findViewById(R.id.contestsText);
        }

        void bind(CombinedLeaderboardEntry entry) {
            rankText.setText("#" + entry.getOverallRank());
            usernameText.setText(entry.getUsername());
            totalSolvesText.setText(entry.getTotalSolves() + " total solved");
            totalPenaltyText.setText(entry.getTotalPenalty() + " total penalty");
            contestsText.setText(entry.getContestsParticipated() + " contests");

            // Highlight top 3
            if (entry.getOverallRank() == 1) {
                rankText.setTextColor(Color.parseColor("#FFD700")); // Gold
                itemView.setBackgroundColor(Color.parseColor("#FFF8E1"));
            } else if (entry.getOverallRank() == 2) {
                rankText.setTextColor(Color.parseColor("#C0C0C0")); // Silver
                itemView.setBackgroundColor(Color.parseColor("#ECEFF1"));
            } else if (entry.getOverallRank() == 3) {
                rankText.setTextColor(Color.parseColor("#CD7F32")); // Bronze
                itemView.setBackgroundColor(Color.parseColor("#FBE9E7"));
            } else {
                rankText.setTextColor(Color.BLACK);
                itemView.setBackgroundColor(Color.WHITE);
            }
        }
    }
}
