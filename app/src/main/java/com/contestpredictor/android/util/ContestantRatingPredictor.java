package com.contestpredictor.android.util;

import com.contestpredictor.android.model.Contestant;

import java.util.List;

/**
 * Dynamic rating predictor using AtCoder-style ranking algorithm
 * Calculates rating changes based on rank
 */
public class ContestantRatingPredictor {
    
    /**
     * Assigns contest ranks to contestants based on problems solved and penalty
     * @param contestants List of contestants
     */
    public static void assignRanks(List<Contestant> contestants) {
        // Sort by problems solved (descending), then by penalty (ascending)
        contestants.sort((a, b) -> {
            if (a.getProblemsSolved() != b.getProblemsSolved()) {
                return b.getProblemsSolved() - a.getProblemsSolved();
            }
            return a.getPenalty() - b.getPenalty();
        });
        
        for (int i = 0; i < contestants.size(); i++) {
            contestants.get(i).setRank(i + 1);
        }
    }
    
    /**
     * Calculates performance rating for a given rank using AtCoder formula
     * Performance = avgRating + 400 * log2(totalParticipants / rank)
     * @param rank Contestant's rank
     * @param totalParticipants Total number of participants
     * @param avgRating Average rating of all participants
     * @return Performance rating
     */
    public static int calculatePerformance(int rank, int totalParticipants, double avgRating) {
        if (rank <= 0 || totalParticipants <= 0) return (int) avgRating;
        
        double performance = avgRating + 400.0 * (Math.log(totalParticipants / (double) rank) / Math.log(2));
        return (int) Math.round(performance);
    }
    
    /**
     * Calculates rating change based on AtCoder algorithm
     * Delta = (Performance - OldRating) * adjustmentFactor
     * Adjustment factor depends on number of contests participated
     * @param oldRating Current rating
     * @param performance Performance in this contest
     * @param contestCount Number of contests participated
     * @return Rating change
     */
    public static int calculateRatingChange(int oldRating, int performance, int contestCount) {
        // Adjustment factor: higher for newer accounts (like AtCoder)
        double adjustmentFactor;
        if (contestCount == 0) {
            adjustmentFactor = 1.0; // First contest
        } else if (contestCount <= 10) {
            adjustmentFactor = 0.9 - (contestCount * 0.05); // Decreasing from 0.9 to 0.4
        } else if (contestCount <= 50) {
            adjustmentFactor = 0.4 - ((contestCount - 10) * 0.005); // Slow decrease
        } else {
            adjustmentFactor = 0.2; // Stable for experienced users
        }
        
        int delta = (int) Math.round((performance - oldRating) * adjustmentFactor);
        return delta;
    }
    
    /**
     * Computes rating changes for all contestants using rank-based AtCoder algorithm
     * No expected rank calculation - purely based on actual rank and average rating
     * @param contestants List of contestants
     */
    public static void computeRatingChanges(List<Contestant> contestants) {
        if (contestants.isEmpty()) return;
        
        int totalParticipants = contestants.size();
        
        // Calculate average rating
        double avgRating = contestants.stream()
            .mapToInt(Contestant::getOldRating)
            .average()
            .orElse(1500.0);
        
        // Calculate performance and delta for each contestant
        for (Contestant contestant : contestants) {
            if (contestant.getRank() == 0) {
                contestant.setDelta(0);
                continue;
            }
            
            int performance = calculatePerformance(
                contestant.getRank(), 
                totalParticipants, 
                avgRating
            );
            
            // Assume average contest participation of 10 (can be customized)
            int contestCount = 10;
            int delta = calculateRatingChange(
                contestant.getOldRating(), 
                performance, 
                contestCount
            );
            
            contestant.setDelta(delta);
        }
    }
    
    /**
     * Updates ratings for all contestants based on their deltas
     * @param contestants List of contestants
     */
    public static void updateRatings(List<Contestant> contestants) {
        for (Contestant contestant : contestants) {
            int newRating = contestant.getOldRating() + contestant.getDelta();
            contestant.setNewRating(newRating);
        }
    }
    
    /**
     * Predict ratings for existing list of contestants using rank-based AtCoder algorithm
     * @param contestants List of contestants with assigned ranks
     */
    public static void predictRatings(List<Contestant> contestants) {
        assignRanks(contestants);
        computeRatingChanges(contestants);
        updateRatings(contestants);
    }
}
