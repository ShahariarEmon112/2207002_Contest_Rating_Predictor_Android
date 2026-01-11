package com.contestpredictor.android.ui.adapter;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.Contestant;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView Adapter for displaying and editing contestants
 */
public class ContestantAdapter extends RecyclerView.Adapter<ContestantAdapter.ContestantViewHolder> {
    
    private List<Contestant> contestants = new ArrayList<>();
    private OnContestantChangeListener changeListener;
    
    public interface OnContestantChangeListener {
        void onContestantChanged(int position, int problemsSolved, int penalty);
    }
    
    public ContestantAdapter(OnContestantChangeListener listener) {
        this.changeListener = listener;
    }
    
    public void setContestants(List<Contestant> newContestants) {
        this.contestants = new ArrayList<>(newContestants);
        notifyDataSetChanged();
    }
    
    @NonNull
    @Override
    public ContestantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contestant, parent, false);
        return new ContestantViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ContestantViewHolder holder, int position) {
        holder.bind(contestants.get(position), position);
    }
    
    @Override
    public int getItemCount() {
        return contestants.size();
    }
    
    class ContestantViewHolder extends RecyclerView.ViewHolder {
        private final TextView handleText;
        private final TextView oldRatingText;
        private final TextView rankText;
        private final EditText problemsSolvedEdit;
        private final EditText penaltyEdit;
        private final TextView deltaText;
        private final TextView newRatingText;
        
        public ContestantViewHolder(@NonNull View itemView) {
            super(itemView);
            handleText = itemView.findViewById(R.id.handleText);
            oldRatingText = itemView.findViewById(R.id.oldRatingText);
            rankText = itemView.findViewById(R.id.rankText);
            problemsSolvedEdit = itemView.findViewById(R.id.problemsSolvedEdit);
            penaltyEdit = itemView.findViewById(R.id.penaltyEdit);
            deltaText = itemView.findViewById(R.id.deltaText);
            newRatingText = itemView.findViewById(R.id.newRatingText);
        }
        
        public void bind(Contestant contestant, int position) {
            handleText.setText(contestant.getHandle());
            oldRatingText.setText(String.valueOf(contestant.getOldRating()));
            rankText.setText(String.valueOf(contestant.getRank()));
            
            // Remove listeners before setting text to avoid triggering change
            problemsSolvedEdit.setTag(null);
            penaltyEdit.setTag(null);
            
            problemsSolvedEdit.setText(String.valueOf(contestant.getProblemsSolved()));
            penaltyEdit.setText(String.valueOf(contestant.getPenalty()));
            
            // Delta with color coding
            int delta = contestant.getDelta();
            String deltaStr = delta > 0 ? "+" + delta : String.valueOf(delta);
            deltaText.setText(deltaStr);
            
            if (delta > 0) {
                deltaText.setTextColor(itemView.getContext().getColor(android.R.color.holo_green_dark));
            } else if (delta < 0) {
                deltaText.setTextColor(itemView.getContext().getColor(android.R.color.holo_red_dark));
            } else {
                deltaText.setTextColor(itemView.getContext().getColor(android.R.color.darker_gray));
            }
            
            newRatingText.setText(String.valueOf(contestant.getNewRating()));
            
            // Add text watchers for editable fields
            problemsSolvedEdit.setTag(position);
            penaltyEdit.setTag(position);
            
            problemsSolvedEdit.addTextChangedListener(new SimpleTextWatcher() {
                @Override
                public void afterTextChanged(Editable s) {
                    if (problemsSolvedEdit.getTag() == null) return;
                    
                    try {
                        int problems = Integer.parseInt(s.toString());
                        int penalty = Integer.parseInt(penaltyEdit.getText().toString());
                        if (changeListener != null) {
                            changeListener.onContestantChanged(position, problems, penalty);
                        }
                    } catch (NumberFormatException e) {
                        // Invalid input, ignore
                    }
                }
            });
            
            penaltyEdit.addTextChangedListener(new SimpleTextWatcher() {
                @Override
                public void afterTextChanged(Editable s) {
                    if (penaltyEdit.getTag() == null) return;
                    
                    try {
                        int problems = Integer.parseInt(problemsSolvedEdit.getText().toString());
                        int penalty = Integer.parseInt(s.toString());
                        if (changeListener != null) {
                            changeListener.onContestantChanged(position, problems, penalty);
                        }
                    } catch (NumberFormatException e) {
                        // Invalid input, ignore
                    }
                }
            });
        }
    }
    
    // Simple TextWatcher helper
    private static class SimpleTextWatcher implements TextWatcher {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        
        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {}
        
        @Override
        public void afterTextChanged(Editable s) {}
    }
}
