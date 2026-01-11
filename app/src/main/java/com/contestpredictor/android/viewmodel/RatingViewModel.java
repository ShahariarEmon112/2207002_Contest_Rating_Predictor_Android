package com.contestpredictor.android.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.contestpredictor.android.model.Contestant;
import com.contestpredictor.android.repository.ContestRepository;
import com.contestpredictor.android.util.ContestantRatingPredictor;

import java.util.ArrayList;
import java.util.List;

/**
 * ViewModel for Rating Predictor Activity
 * Manages contestant data and rating calculations with offline support
 */
public class RatingViewModel extends AndroidViewModel {
    
    private final MutableLiveData<List<Contestant>> contestants = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> statusMessage = new MutableLiveData<>("");
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final MutableLiveData<Statistics> statistics = new MutableLiveData<>(new Statistics());
    private final MutableLiveData<Boolean> isOfflineData = new MutableLiveData<>(false);
    
    private final ContestRepository repository;
    
    public RatingViewModel(@NonNull Application application) {
        super(application);
        this.repository = new ContestRepository(application);
    }
    
    public LiveData<List<Contestant>> getContestants() {
        return contestants;
    }
    
    public LiveData<String> getStatusMessage() {
        return statusMessage;
    }
    
    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }
    
    public LiveData<Statistics> getStatistics() {
        return statistics;
    }
    
    public LiveData<Boolean> getIsOfflineData() {
        return isOfflineData;
    }
    
    /**
     * Fetches contestants from API or cache
     */
    public void fetchContestants(int limit) {
        isLoading.setValue(true);
        statusMessage.setValue("Fetching contestants...");
        isOfflineData.setValue(false);
        
        repository.fetchContestants(limit, new ContestRepository.RepositoryCallback() {
            @Override
            public void onSuccess(List<Contestant> fetchedContestants) {
                contestants.setValue(fetchedContestants);
                recalculateRankingsAndRatings();
                statusMessage.setValue("Successfully fetched " + fetchedContestants.size() + " contestants");
                isLoading.setValue(false);
            }
            
            @Override
            public void onError(String error) {
                statusMessage.setValue("Error: " + error);
                isLoading.setValue(false);
            }
            
            @Override
            public void onCachedData() {
                isOfflineData.setValue(true);
                statusMessage.setValue("Loaded from offline cache");
            }
        });
    }
    
    /**
     * Recalculates rankings and ratings for all contestants
     */
    public void recalculateRankingsAndRatings() {
        List<Contestant> currentList = contestants.getValue();
        if (currentList == null || currentList.isEmpty()) {
            return;
        }
        
        // Perform calculation in background to avoid UI freeze
        new Thread(() -> {
            ContestantRatingPredictor.assignRanks(currentList);
            ContestantRatingPredictor.computeRatingChanges(currentList);
            ContestantRatingPredictor.updateRatings(currentList);
            
            // Update UI on main thread
            contestants.postValue(new ArrayList<>(currentList));
            updateStatistics(currentList);
        }).start();
    }
    
    /**
     * Updates a contestant's data and recalculates
     */
    public void updateContestant(int position, int problemsSolved, int penalty) {
        List<Contestant> currentList = contestants.getValue();
        if (currentList == null || position >= currentList.size()) {
            return;
        }
        
        Contestant contestant = currentList.get(position);
        contestant.setProblemsSolved(problemsSolved);
        contestant.setPenalty(penalty);
        
        recalculateRankingsAndRatings();
        statusMessage.setValue("Updated " + contestant.getHandle() + " - Rankings recalculated");
    }
    
    /**
     * Clears all contestant data
     */
    public void clearContestants() {
        contestants.setValue(new ArrayList<>());
        statistics.setValue(new Statistics());
        statusMessage.setValue("All data cleared");
    }
    
    /**
     * Deletes all contestants from database (admin function)
     */
    public void deleteAllContestants() {
        repository.deleteAllContestants();
        contestants.setValue(new ArrayList<>());
        statistics.setValue(new Statistics());
        statusMessage.setValue("All contestants deleted from database");
    }
    
    /**
     * Get all contestants as LiveData (for admin dashboard)
     */
    public LiveData<List<Contestant>> getAllContestants() {
        return contestants;
    }
    
    /**
     * Updates statistics based on current contestants
     */
    private void updateStatistics(List<Contestant> contestantList) {
        Statistics stats = new Statistics();
        
        if (contestantList.isEmpty()) {
            statistics.postValue(stats);
            return;
        }
        
        stats.totalContestants = contestantList.size();
        
        double avgDelta = contestantList.stream()
                .mapToInt(Contestant::getDelta)
                .average()
                .orElse(0.0);
        stats.avgDelta = avgDelta;
        
        stats.maxGain = contestantList.stream()
                .mapToInt(Contestant::getDelta)
                .max()
                .orElse(0);
        
        stats.maxLoss = contestantList.stream()
                .mapToInt(Contestant::getDelta)
                .min()
                .orElse(0);
        
        statistics.postValue(stats);
    }
    
    /**
     * Statistics data class
     */
    public static class Statistics {
        public int totalContestants = 0;
        public double avgDelta = 0.0;
        public int maxGain = 0;
        public int maxLoss = 0;
    }
}
