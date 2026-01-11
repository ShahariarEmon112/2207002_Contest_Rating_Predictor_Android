package com.contestpredictor.android.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.LeaderboardContest;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class LeaderboardContestAdapter extends RecyclerView.Adapter<LeaderboardContestAdapter.ViewHolder> {

    private List<LeaderboardContest> contests;
    private OnContestClickListener clickListener;
    private OnContestDeleteListener deleteListener;

    public interface OnContestClickListener {
        void onContestClick(LeaderboardContest contest);
    }

    public interface OnContestDeleteListener {
        void onContestDelete(LeaderboardContest contest);
    }

    public LeaderboardContestAdapter(List<LeaderboardContest> contests, 
                                    OnContestClickListener clickListener,
                                    OnContestDeleteListener deleteListener) {
        this.contests = contests;
        this.clickListener = clickListener;
        this.deleteListener = deleteListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_leaderboard_contest, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(contests.get(position), clickListener, deleteListener);
    }

    @Override
    public int getItemCount() {
        return contests.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView contestIdText, contestNameText, statusText, participantsText;
        Button viewButton, deleteButton;

        ViewHolder(View itemView) {
            super(itemView);
            contestIdText = itemView.findViewById(R.id.contestIdText);
            contestNameText = itemView.findViewById(R.id.contestNameText);
            statusText = itemView.findViewById(R.id.statusText);
            participantsText = itemView.findViewById(R.id.participantsText);
            viewButton = itemView.findViewById(R.id.viewButton);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }

        void bind(LeaderboardContest contest, OnContestClickListener clickListener, 
                 OnContestDeleteListener deleteListener) {
            contestIdText.setText(contest.getContestId());
            contestNameText.setText(contest.getContestName());
            statusText.setText(contest.isActive() ? "Active" : "Inactive");
            participantsText.setText(contest.getTotalParticipants() + " participants");

            if (clickListener != null) {
                itemView.setOnClickListener(v -> clickListener.onContestClick(contest));
                viewButton.setOnClickListener(v -> clickListener.onContestClick(contest));
                viewButton.setVisibility(View.VISIBLE);
            } else {
                itemView.setOnClickListener(null);
                viewButton.setOnClickListener(null);
                viewButton.setVisibility(View.GONE);
            }

            if (deleteListener != null) {
                deleteButton.setOnClickListener(v -> deleteListener.onContestDelete(contest));
                deleteButton.setVisibility(View.VISIBLE);
            } else {
                deleteButton.setOnClickListener(null);
                deleteButton.setVisibility(View.GONE);
            }
        }
    }
}
