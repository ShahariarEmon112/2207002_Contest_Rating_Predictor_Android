package com.contestpredictor.android.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.database.ContestEntity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Adapter for displaying contests in RecyclerView
 */
public class ContestAdapter extends RecyclerView.Adapter<ContestAdapter.ContestViewHolder> {

    private List<ContestEntity> contests;
    private OnContestActionListener listener;

    public interface OnContestActionListener {
        void onViewContest(ContestEntity contest);
        void onDeleteContest(ContestEntity contest);
    }

    public ContestAdapter(List<ContestEntity> contests, OnContestActionListener listener) {
        this.contests = contests;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ContestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_contest, parent, false);
        return new ContestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContestViewHolder holder, int position) {
        ContestEntity contest = contests.get(position);
        holder.bind(contest, listener);
    }

    @Override
    public int getItemCount() {
        return contests.size();
    }

    public void updateContests(List<ContestEntity> newContests) {
        this.contests = newContests;
        notifyDataSetChanged();
    }

    static class ContestViewHolder extends RecyclerView.ViewHolder {
        private TextView contestIdText;
        private TextView contestNameText;
        private TextView dateText;
        private TextView durationText;
        private TextView badgeText;
        private TextView participantsText;

        public ContestViewHolder(@NonNull View itemView) {
            super(itemView);
            contestIdText = itemView.findViewById(R.id.contestIdText);
            contestNameText = itemView.findViewById(R.id.contestNameText);
            dateText = itemView.findViewById(R.id.dateText);
            durationText = itemView.findViewById(R.id.durationText);
            badgeText = itemView.findViewById(R.id.badgeText);
            participantsText = itemView.findViewById(R.id.participantsText);
        }

        public void bind(ContestEntity contest, OnContestActionListener listener) {
            contestIdText.setText(contest.getContestId());
            contestNameText.setText(contest.getContestName());
            
            SimpleDateFormat sdf = new SimpleDateFormat("📅 MMM dd, yyyy HH:mm", Locale.getDefault());
            dateText.setText(sdf.format(new Date(contest.getDateTime())));

            durationText.setText("⏱️ " + contest.getDuration() + " mins");

            String status = contest.isPast() ? "PAST" : "UPCOMING";
            badgeText.setText(status);
            badgeText.setBackgroundColor(contest.isPast() ?
                ContextCompat.getColor(itemView.getContext(), android.R.color.holo_red_light) :
                ContextCompat.getColor(itemView.getContext(), android.R.color.holo_green_light));
            badgeText.setTextColor(ContextCompat.getColor(itemView.getContext(), android.R.color.white));

            // Handle item click for viewing contest
            itemView.setOnClickListener(v -> listener.onViewContest(contest));

            // Handle long click for deleting contest
            itemView.setOnLongClickListener(v -> {
                listener.onDeleteContest(contest);
                return true;
            });
        }
    }
}
