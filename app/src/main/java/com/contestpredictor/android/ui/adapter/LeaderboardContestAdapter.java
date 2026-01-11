package com.contestpredictor.android.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.LeaderboardContest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Adapter for displaying leaderboard contests
 */
public class LeaderboardContestAdapter extends RecyclerView.Adapter<LeaderboardContestAdapter.ViewHolder> {

    private List<LeaderboardContest> contests = new ArrayList<>();
    private OnContestClickListener listener;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());

    public interface OnContestClickListener {
        void onContestClick(LeaderboardContest contest);
    }

    public LeaderboardContestAdapter(OnContestClickListener listener) {
        this.listener = listener;
    }

    public void setContests(List<LeaderboardContest> contests) {
        this.contests = contests != null ? contests : new ArrayList<>();
        notifyDataSetChanged();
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
        LeaderboardContest contest = contests.get(position);
        holder.bind(contest);
    }

    @Override
    public int getItemCount() {
        return contests.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private TextView contestNameText;
        private TextView contestIdText;
        private TextView descriptionText;
        private TextView dateText;
        private TextView statusText;
        private TextView problemsText;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            contestNameText = itemView.findViewById(R.id.contestNameText);
            contestIdText = itemView.findViewById(R.id.contestIdText);
            descriptionText = itemView.findViewById(R.id.descriptionText);
            dateText = itemView.findViewById(R.id.dateText);
            statusText = itemView.findViewById(R.id.statusText);
            problemsText = itemView.findViewById(R.id.problemsText);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onContestClick(contests.get(position));
                }
            });
        }

        void bind(LeaderboardContest contest) {
            contestNameText.setText(contest.getContestName());
            contestIdText.setText(contest.getContestId());
            descriptionText.setText(contest.getDescription());
            dateText.setText("📅 " + dateFormat.format(new Date(contest.getStartDate())));
            problemsText.setText("📝 " + contest.getMaxProblems() + " problems");

            if (contest.isStandingsFinalized()) {
                statusText.setText("✅ Finalized");
            } else if (contest.isActive()) {
                statusText.setText("🟢 Active");
            } else {
                statusText.setText("⏸️ Inactive");
            }
        }
    }
}
