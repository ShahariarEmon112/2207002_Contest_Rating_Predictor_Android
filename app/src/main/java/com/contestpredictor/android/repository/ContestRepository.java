package com.contestpredictor.android.repository;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import androidx.lifecycle.LiveData;

import com.contestpredictor.android.database.AppDatabase;
import com.contestpredictor.android.database.ContestantDao;
import com.contestpredictor.android.database.ContestantEntity;
import com.contestpredictor.android.database.ContestEntity;
import com.contestpredictor.android.model.Contestant;
import com.contestpredictor.android.model.Contest;
import com.contestpredictor.android.network.CodeforcesApiService;
import com.contestpredictor.android.network.CodeforcesResponse;
import com.contestpredictor.android.network.RetrofitClient;
import com.contestpredictor.android.util.PreferencesManager;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repository for fetching and managing contestant data with offline support
 */
public class ContestRepository {
    
    private final CodeforcesApiService apiService;
    private final ExecutorService executorService;
    private final Handler mainHandler;
    private final ContestantDao contestantDao;
    private final com.contestpredictor.android.database.ContestDao contestDao;
    private final PreferencesManager preferencesManager;
    private final Context context;
    private final FirebaseFirestore firestore;
    
    public ContestRepository(Context context) {
        this.context = context;
        this.apiService = RetrofitClient.getApiService();
        this.executorService = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.contestantDao = AppDatabase.getInstance(context).contestantDao();
        this.contestDao = AppDatabase.getInstance(context).contestDao();
        this.preferencesManager = PreferencesManager.getInstance(context);
        this.firestore = FirebaseFirestore.getInstance();
    }

    /**
     * Callback for contest write operations.
     */
    public interface ContestWriteCallback {
        void onSuccess();
        void onError(String message);
    }

    /**
     * Creates a contest in local SQLite (Room) and syncs to Firebase (Firestore) best-effort.
     */
    public void createContest(Contest contest, ContestWriteCallback callback) {
        executorService.execute(() -> {
            try {
                ContestEntity entity = contestToEntity(contest);
                // Prevent accidental overwrite if same ID already exists
                ContestEntity existing = contestDao.getContestById(entity.getContestId());
                if (existing != null) {
                    postError(callback, "Contest ID already exists");
                    return;
                }

                contestDao.insert(entity);
                syncContestToFirestore(entity);
                postSuccess(callback);
            } catch (Exception e) {
                postError(callback, e.getMessage());
            }
        });
    }

    /**
     * Best-effort: pulls contests from Firestore and upserts them into Room.
     */
    public void syncContestsFromFirestore(Runnable onComplete) {
        firestore.collection("contests")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> executorService.execute(() -> {
                    upsertFirestoreContests(queryDocumentSnapshots);
                    if (onComplete != null) {
                        mainHandler.post(onComplete);
                    }
                }))
                .addOnFailureListener(e -> {
                    if (onComplete != null) {
                        mainHandler.post(onComplete);
                    }
                });
    }

    /**
     * Deletes contest from local SQLite (Room) and Firestore best-effort.
     */
    public void deleteContestById(String contestId, ContestWriteCallback callback) {
        executorService.execute(() -> {
            try {
                ContestEntity entity = contestDao.getContestById(contestId);
                if (entity == null) {
                    postError(callback, "Contest not found");
                    return;
                }
                contestDao.delete(entity);
                firestore.collection("contests").document(contestId).delete();
                postSuccess(callback);
            } catch (Exception e) {
                postError(callback, e.getMessage());
            }
        });
    }

    private void upsertFirestoreContests(QuerySnapshot snapshots) {
        if (snapshots == null) return;
        for (com.google.firebase.firestore.DocumentSnapshot doc : snapshots.getDocuments()) {
            try {
                String contestId = doc.getId();
                String contestName = doc.getString("contestName");
                Long dateTime = doc.getLong("dateTime");
                Long duration = doc.getLong("duration");
                Boolean isPast = doc.getBoolean("isPast");
                String createdByAdmin = doc.getString("createdByAdmin");
                Long maxParticipants = doc.getLong("maxParticipants");
                Boolean registrationOpen = doc.getBoolean("registrationOpen");

                if (contestId == null) continue;
                ContestEntity entity = new ContestEntity(
                        contestId,
                        contestName != null ? contestName : "",
                        dateTime != null ? dateTime : 0L,
                        duration != null ? duration.intValue() : 0,
                        isPast != null && isPast,
                        createdByAdmin != null ? createdByAdmin : "admin",
                        maxParticipants != null ? maxParticipants.intValue() : 1000,
                        registrationOpen == null || registrationOpen
                );
                contestDao.insert(entity);
            } catch (Exception ignored) {
                // Best-effort sync; ignore malformed remote docs
            }
        }
    }

    private ContestEntity contestToEntity(Contest contest) {
        boolean isPast = contest.isPast();
        String createdBy = contest.getCreatedByAdmin() != null ? contest.getCreatedByAdmin() : "admin";
        int maxParticipants = contest.getMaxParticipants() > 0 ? contest.getMaxParticipants() : 1000;
        boolean registrationOpen = !isPast;
        return new ContestEntity(
                contest.getContestId(),
                contest.getContestName(),
                contest.getDateTime(),
                contest.getDuration(),
                isPast,
                createdBy,
                maxParticipants,
                registrationOpen
        );
    }

    private void syncContestToFirestore(ContestEntity entity) {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("contestId", entity.getContestId());
            data.put("contestName", entity.getContestName());
            data.put("dateTime", entity.getDateTime());
            data.put("duration", entity.getDuration());
            data.put("isPast", entity.isPast());
            data.put("createdByAdmin", entity.getCreatedByAdmin());
            data.put("maxParticipants", entity.getMaxParticipants());
            data.put("registrationOpen", entity.isRegistrationOpen());
            firestore.collection("contests").document(entity.getContestId()).set(data);
        } catch (Exception ignored) {
            // Best-effort cloud sync
        }
    }

    private void postSuccess(ContestWriteCallback callback) {
        if (callback == null) return;
        mainHandler.post(callback::onSuccess);
    }

    private void postError(ContestWriteCallback callback, String message) {
        if (callback == null) return;
        mainHandler.post(() -> callback.onError(message));
    }
    
    /**
     * Fetches contestants from API or cache depending on offline mode
     * @param limit Maximum number of contestants to fetch
     * @param callback Callback with result or error
     */
    public void fetchContestants(int limit, RepositoryCallback callback) {
        // Check if offline mode is enabled
        if (preferencesManager.isOfflineMode()) {
            loadFromCache(callback);
            return;
        }
        
        // Try to fetch from API first
        fetchFromApi(limit, callback);
    }
    
    /**
     * Fetch contestants from Codeforces API and cache them
     */
    private void fetchFromApi(int limit, RepositoryCallback callback) {
        apiService.getRatedUsers(true).enqueue(new Callback<CodeforcesResponse>() {
            @Override
            public void onResponse(Call<CodeforcesResponse> call, Response<CodeforcesResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CodeforcesResponse cfResponse = response.body();
                    
                    if ("OK".equals(cfResponse.getStatus())) {
                        List<Contestant> contestants = new ArrayList<>();
                        List<CodeforcesResponse.UserData> users = cfResponse.getResult();
                        
                        int count = Math.min(limit, users.size());
                        for (int i = 0; i < count; i++) {
                            CodeforcesResponse.UserData user = users.get(i);
                            Contestant contestant = new Contestant(user.getHandle(), user.getRating());
                            
                            // Initialize with random contest data for demonstration
                            contestant.setProblemsSolved((int)(Math.random() * 8) + 1); // 1-8 problems
                            contestant.setPenalty((int)(Math.random() * 300) + 10); // 10-310 minutes
                            
                            contestants.add(contestant);
                        }
                        
                        // Cache data in Room database
                        cacheContestants(contestants);
                        
                        // Update last sync time
                        preferencesManager.setLastSyncTime(System.currentTimeMillis());
                        
                        callback.onSuccess(contestants);
                    } else {
                        // Try to load from cache if API fails
                        callback.onError("API Error: " + cfResponse.getComment());
                        loadFromCache(callback);
                    }
                } else {
                    // Try to load from cache if request fails
                    callback.onError("Failed to fetch data: " + response.message());
                    loadFromCache(callback);
                }
            }
            
            @Override
            public void onFailure(Call<CodeforcesResponse> call, Throwable t) {
                // Try to load from cache if network fails
                callback.onError("Network error: " + t.getMessage());
                loadFromCache(callback);
            }
        });
    }
    
    /**
     * Load contestants from cache (Room database)
     */
    private void loadFromCache(RepositoryCallback callback) {
        executorService.execute(() -> {
            LiveData<List<ContestantEntity>> cachedData = contestantDao.getAllContestants();
            mainHandler.post(() -> {
                cachedData.observeForever(entities -> {
                    if (entities != null && !entities.isEmpty()) {
                        List<Contestant> contestants = convertEntitiesToContestants(entities);
                        callback.onSuccess(contestants);
                        callback.onCachedData();
                    } else {
                        callback.onError("No cached data available");
                    }
                });
            });
        });
    }
    
    /**
     * Cache contestants to Room database
     */
    private void cacheContestants(List<Contestant> contestants) {
        executorService.execute(() -> {
            List<ContestantEntity> entities = new ArrayList<>();
            String contestId = String.valueOf(System.currentTimeMillis());
            
            for (Contestant contestant : contestants) {
                ContestantEntity entity = new ContestantEntity();
                entity.setHandle(contestant.getHandle());
                entity.setRating(contestant.getOldRating());
                entity.setProblemsSolved(contestant.getProblemsSolved());
                entity.setPenalty(contestant.getPenalty());
                entity.setRank(contestant.getRank());
                entity.setRatingChange(contestant.getDelta());
                entity.setNewRating(contestant.getNewRating());
                entity.setContestId(contestId);
                entity.setTimestamp(System.currentTimeMillis());
                
                entities.add(entity);
            }
            
            contestantDao.insertAll(entities);
        });
    }
    
    /**
     * Convert entities to contestants
     */
    private List<Contestant> convertEntitiesToContestants(List<ContestantEntity> entities) {
        List<Contestant> contestants = new ArrayList<>();
        
        for (ContestantEntity entity : entities) {
            Contestant contestant = new Contestant(entity.getHandle(), entity.getRating());
            contestant.setProblemsSolved(entity.getProblemsSolved());
            contestant.setPenalty(entity.getPenalty());
            contestant.setRank(entity.getRank());
            contestant.setDelta(entity.getRatingChange());
            contestant.setNewRating(entity.getNewRating());
            
            contestants.add(contestant);
        }
        
        return contestants;
    }
    
    /**
     * Clear all cached data
     */
    public void clearCache() {
        executorService.execute(() -> contestantDao.deleteAll());
    }
    
    /**
     * Delete all contestants from database (admin function)
     */
    public void deleteAllContestants() {
        executorService.execute(() -> contestantDao.deleteAll());
    }
    
    /**
     * Get cache size
     */
    public void getCacheSize(CacheSizeCallback callback) {
        executorService.execute(() -> {
            int count = contestantDao.getContestantCount();
            mainHandler.post(() -> callback.onCacheSize(count));
        });
    }
    
    /**
     * Callback interface for repository operations
     */
    public interface RepositoryCallback {
        void onSuccess(List<Contestant> contestants);
        void onError(String error);
        
        default void onCachedData() {
            // Optional callback for when data comes from cache
        }
    }
    
    /**
     * Callback for cache size
     */
    public interface CacheSizeCallback {
        void onCacheSize(int count);
    }
    
    // Synchronous methods for admin operations
    public List<com.contestpredictor.android.database.ContestEntity> getAllContestsSync() {
        return contestDao.getAllContests();
    }
    
    public void deleteContestSync(com.contestpredictor.android.database.ContestEntity contest) {
        contestDao.delete(contest);
        // Best-effort cloud delete
        try {
            firestore.collection("contests").document(contest.getContestId()).delete();
        } catch (Exception ignored) {
        }
    }
}

