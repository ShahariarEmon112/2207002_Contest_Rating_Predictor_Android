package com.contestpredictor.android.ui.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.Contest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Adapter for displaying contests in a RecyclerView
 */
public class ContestAdapter extends RecyclerView.Adapter<ContestAdapter.ContestViewHolder> {

    private List<Contest> contests = new ArrayList<>();
    private OnContestClickListener listener;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault());

    public interface OnContestClickListener {
        void onContestClick(Contest contest);
    }

    public ContestAdapter(OnContestClickListener listener) {
        this.listener = listener;
    }

    public void setContests(List<Contest> contests) {
        this.contests = contests != null ? contests : new ArrayList<>();
        notifyDataSetChanged();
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
        Contest contest = contests.get(position);
        holder.bind(contest);
    }

    @Override
    public int getItemCount() {
        return contests.size();
    }

    class ContestViewHolder extends RecyclerView.ViewHolder {
        private TextView badgeText;
        private TextView contestIdText;
        private TextView contestNameText;
        private TextView dateText;
        private TextView durationText;
        private TextView participantsText;

        ContestViewHolder(@NonNull View itemView) {
            super(itemView);
            badgeText = itemView.findViewById(R.id.badgeText);
            contestIdText = itemView.findViewById(R.id.contestIdText);
            contestNameText = itemView.findViewById(R.id.contestNameText);
            dateText = itemView.findViewById(R.id.dateText);
            durationText = itemView.findViewById(R.id.durationText);
            participantsText = itemView.findViewById(R.id.participantsText);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onContestClick(contests.get(position));
                }
            });
        }

        void bind(Contest contest) {
            contestIdText.setText(contest.getContestId());
            contestNameText.setText(contest.getContestName());
            dateText.setText("📅 " + dateFormat.format(new Date(contest.getDateTime())));
            durationText.setText("⏱️ " + contest.getDuration() + " mins");
            participantsText.setText("👥 " + contest.getParticipants().size() + " participants");

            if (contest.isPast()) {
                badgeText.setText("PAST");
                badgeText.setBackgroundColor(Color.parseColor("#E0E0E0"));
                badgeText.setTextColor(Color.parseColor("#666666"));
            } else {
                badgeText.setText("UPCOMING");
                badgeText.setBackgroundColor(Color.parseColor("#4CAF50"));
                badgeText.setTextColor(Color.WHITE);
            }
        }
    }
}
