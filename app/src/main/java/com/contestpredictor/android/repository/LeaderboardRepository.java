package com.contestpredictor.android.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.contestpredictor.android.database.*;
import com.contestpredictor.android.model.*;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Repository for Leaderboard operations
 */
public class LeaderboardRepository {
    private static LeaderboardRepository instance;
    private LeaderboardContestDao contestDao;
    private LeaderboardEntryDao entryDao;
    private LeaderboardRegistrationDao registrationDao;
    private ExecutorService executor;
    private FirebaseFirestore firestore;

    private static final String FS_CONTESTS = "leaderboard_contests";

    private LeaderboardRepository(Context context) {
        AppDatabase database = AppDatabase.getInstance(context);
        contestDao = database.leaderboardContestDao();
        entryDao = database.leaderboardEntryDao();
        registrationDao = database.leaderboardRegistrationDao();
        executor = Executors.newSingleThreadExecutor();
        firestore = FirebaseFirestore.getInstance();
        initializeSampleData();
    }

    public static synchronized LeaderboardRepository getInstance(Context context) {
        if (instance == null) {
            instance = new LeaderboardRepository(context.getApplicationContext());
        }
        return instance;
    }

    private void initializeSampleData() {
        executor.execute(() -> {
            if (contestDao.getContestCount() == 0) {
                long now = System.currentTimeMillis();
                // Create sample leaderboard contests
                LeaderboardContestEntity contest1 = new LeaderboardContestEntity(
                    "LC001", "KUET Intra Team Contest 2024",
                    "Annual team formation contest for KUET students",
                    now - 86400000 * 30, now - 86400000 * 29, 10,
                    true, true, "admin", now - 86400000 * 35
                );
                LeaderboardContestEntity contest2 = new LeaderboardContestEntity(
                    "LC002", "KUET Practice Round",
                    "Practice round before the main event",
                    now - 86400000 * 7, now - 86400000 * 6, 8,
                    true, true, "admin", now - 86400000 * 10
                );
                LeaderboardContestEntity contest3 = new LeaderboardContestEntity(
                    "LC003", "Upcoming Team Selection",
                    "Team selection for regional contest",
                    now + 86400000 * 7, now + 86400000 * 8, 12,
                    true, false, "admin", now
                );

                contestDao.insert(contest1);
                contestDao.insert(contest2);
                contestDao.insert(contest3);

                // Add sample entries for finalized contests
                String[] sampleUsers = {"user001", "user002", "user003", "user004", "user005"};
                for (int i = 0; i < sampleUsers.length; i++) {
                    LeaderboardEntryEntity entry1 = new LeaderboardEntryEntity(
                        sampleUsers[i], "LC001", i + 1,
                        10 - i, (i + 1) * 20, (i + 1) * 3600000L, "Completed"
                    );
                    LeaderboardEntryEntity entry2 = new LeaderboardEntryEntity(
                        sampleUsers[i], "LC002", i + 1,
                        8 - i, (i + 1) * 15, (i + 1) * 3000000L, "Completed"
                    );
                    entryDao.insert(entry1);
                    entryDao.insert(entry2);

                    // Register users for contests
                    registrationDao.insert(new LeaderboardRegistrationEntity("LC001", sampleUsers[i], now - 86400000 * 32));
                    registrationDao.insert(new LeaderboardRegistrationEntity("LC002", sampleUsers[i], now - 86400000 * 9));
                }
            }
        });
    }

    // Contest operations
    public void createContest(LeaderboardContest contest, CreateCallback callback) {
        executor.execute(() -> {
            try {
                LeaderboardContestEntity entity = contestToEntity(contest);
                contestDao.insert(entity);
                syncContestToFirestore(entity);
                callback.onSuccess();
            } catch (Exception e) {
                callback.onError(e.getMessage());
            }
        });
    }

    public void deleteContest(LeaderboardContest contest, UpdateCallback callback) {
        if (contest == null) {
            callback.onError("Contest not found");
            return;
        }
        deleteContestById(contest.getContestId(), callback);
    }

    public void deleteContestById(String contestId, UpdateCallback callback) {
        executor.execute(() -> {
            try {
                LeaderboardContestEntity entity = contestDao.getContestById(contestId);
                if (entity == null) {
                    callback.onError("Contest not found");
                    return;
                }
                // Delete contest + dependent data locally
                contestDao.delete(entity);
                entryDao.deleteByContest(contestId);
                registrationDao.deleteByContest(contestId);

                // Best-effort cloud delete
                try {
                    firestore.collection(FS_CONTESTS).document(contestId).delete();
                } catch (Exception ignored) {
                }

                callback.onSuccess();
            } catch (Exception e) {
                callback.onError(e.getMessage());
            }
        });
    }

    /**
     * Best-effort: pulls contests + registrations from Firestore and upserts into Room.
     */
    public void syncFromFirestore(Runnable onComplete) {
        firestore.collection(FS_CONTESTS)
                .get()
                .addOnSuccessListener(snapshots -> executor.execute(() -> {
                    upsertContestsFromFirestore(snapshots);
                    if (onComplete != null) onComplete.run();
                }))
                .addOnFailureListener(e -> {
                    if (onComplete != null) onComplete.run();
                });
    }

    public void getAllContests(ContestsCallback callback) {
        executor.execute(() -> {
            List<LeaderboardContestEntity> entities = contestDao.getAllContests();
            List<LeaderboardContest> contests = new ArrayList<>();
            for (LeaderboardContestEntity entity : entities) {
                contests.add(entityToContest(entity));
            }
            callback.onSuccess(contests);
        });
    }

    public LiveData<List<LeaderboardContestEntity>> getAllContestsLive() {
        return contestDao.getAllContestsLive();
    }

    public void getContestById(String contestId, ContestCallback callback) {
        executor.execute(() -> {
            LeaderboardContestEntity entity = contestDao.getContestById(contestId);
            if (entity != null) {
                callback.onSuccess(entityToContest(entity));
            } else {
                callback.onError("Contest not found");
            }
        });
    }

    public void updateContestStatus(String contestId, boolean isActive, UpdateCallback callback) {
        executor.execute(() -> {
            contestDao.updateActiveStatus(contestId, isActive);
            callback.onSuccess();
        });
    }

    public void finalizeContest(String contestId, UpdateCallback callback) {
        executor.execute(() -> {
            contestDao.updateFinalizedStatus(contestId, true);
            callback.onSuccess();
        });
    }

    // Registration operations
    public void registerUser(String contestId, String username, UpdateCallback callback) {
        executor.execute(() -> {
            if (registrationDao.isUserRegistered(contestId, username) > 0) {
                callback.onError("Already registered");
                return;
            }
            LeaderboardRegistrationEntity registration = new LeaderboardRegistrationEntity(
                contestId, username, System.currentTimeMillis()
            );
            registrationDao.insert(registration);
            syncRegistrationToFirestore(contestId, username, registration.getRegisteredAt());
            callback.onSuccess();
        });
    }

    public void unregisterUser(String contestId, String username, UpdateCallback callback) {
        executor.execute(() -> {
            registrationDao.unregister(contestId, username);
            // Best-effort cloud delete
            try {
                firestore.collection(FS_CONTESTS)
                        .document(contestId)
                        .collection("registrations")
                        .document(username)
                        .delete();
            } catch (Exception ignored) {
            }
            callback.onSuccess();
        });
    }

    public void isUserRegistered(String contestId, String username, CheckCallback callback) {
        executor.execute(() -> {
            int count = registrationDao.isUserRegistered(contestId, username);
            callback.onResult(count > 0);
        });
    }

    public void getRegisteredContests(String username, ContestsCallback callback) {
        executor.execute(() -> {
            List<LeaderboardRegistrationEntity> registrations = registrationDao.getRegistrationsByUser(username);
            List<LeaderboardContest> contests = new ArrayList<>();
            for (LeaderboardRegistrationEntity reg : registrations) {
                LeaderboardContestEntity entity = contestDao.getContestById(reg.getContestId());
                if (entity != null) {
                    contests.add(entityToContest(entity));
                }
            }
            callback.onSuccess(contests);
        });
    }

    public interface UsersCallback {
        void onSuccess(List<String> usernames);
        default void onError(String message) {}
    }

    public void getRegisteredUsersForContest(String contestId, UsersCallback callback) {
        executor.execute(() -> {
            try {
                List<String> usernames = registrationDao.getRegisteredUsernames(contestId);
                callback.onSuccess(usernames != null ? usernames : new ArrayList<>());
            } catch (Exception e) {
                callback.onError(e.getMessage());
            }
        });
    }

    // Entry operations
    public void addEntry(LeaderboardEntry entry, UpdateCallback callback) {
        executor.execute(() -> {
            try {
                // Enforce: only registered users can have standings (mirrors desktop controller)
                if (registrationDao.isUserRegistered(entry.getContestId(), entry.getUsername()) <= 0) {
                    callback.onError("User is not registered for this contest");
                    return;
                }

                // Upsert by (contestId, username)
                LeaderboardEntryEntity existing = entryDao.getEntry(entry.getContestId(), entry.getUsername());
                if (existing != null) {
                    existing.setSolveCount(entry.getSolveCount());
                    existing.setTotalPenalty(entry.getTotalPenalty());
                    existing.setTotalTime(entry.getTotalTime());
                    existing.setStatus(entry.getStatus());
                    entryDao.update(existing);
                } else {
                    LeaderboardEntryEntity entity = entryToEntity(entry);
                    entryDao.insert(entity);
                }

                recalculateRankingsInternal(entry.getContestId());
                callback.onSuccess();
            } catch (Exception e) {
                callback.onError(e.getMessage());
            }
        });
    }

    public void updateEntry(LeaderboardEntry entry, UpdateCallback callback) {
        executor.execute(() -> {
            try {
                if (registrationDao.isUserRegistered(entry.getContestId(), entry.getUsername()) <= 0) {
                    callback.onError("User is not registered for this contest");
                    return;
                }
                LeaderboardEntryEntity existing = entryDao.getEntry(entry.getContestId(), entry.getUsername());
                if (existing == null) {
                    callback.onError("Entry not found");
                    return;
                }

                existing.setSolveCount(entry.getSolveCount());
                existing.setTotalPenalty(entry.getTotalPenalty());
                existing.setTotalTime(entry.getTotalTime());
                existing.setStatus(entry.getStatus());
                // rank will be recalculated
                entryDao.update(existing);
                recalculateRankingsInternal(entry.getContestId());
                callback.onSuccess();
            } catch (Exception e) {
                callback.onError(e.getMessage());
            }
        });
    }

    public void deleteEntry(String contestId, String username, UpdateCallback callback) {
        executor.execute(() -> {
            try {
                entryDao.deleteByContestAndUser(contestId, username);
                recalculateRankingsInternal(contestId);
                callback.onSuccess();
            } catch (Exception e) {
                callback.onError(e.getMessage());
            }
        });
    }

    public void recalculateRankings(String contestId, UpdateCallback callback) {
        executor.execute(() -> {
            try {
                recalculateRankingsInternal(contestId);
                callback.onSuccess();
            } catch (Exception e) {
                callback.onError(e.getMessage());
            }
        });
    }

    private void recalculateRankingsInternal(String contestId) {
        List<LeaderboardEntryEntity> entities = entryDao.getEntriesByContest(contestId);
        if (entities == null || entities.isEmpty()) return;

        // Sort by solves desc then penalty asc (like desktop)
        entities.sort((a, b) -> {
            if (a.getSolveCount() != b.getSolveCount()) {
                return b.getSolveCount() - a.getSolveCount();
            }
            return a.getTotalPenalty() - b.getTotalPenalty();
        });

        for (int i = 0; i < entities.size(); i++) {
            LeaderboardEntryEntity entity = entities.get(i);
            entity.setRank(i + 1);
            entryDao.update(entity);
        }
    }

    public void getContestStandings(String contestId, EntriesCallback callback) {
        executor.execute(() -> {
            List<LeaderboardEntryEntity> entities = entryDao.getEntriesByContest(contestId);
            List<LeaderboardEntry> entries = new ArrayList<>();
            for (LeaderboardEntryEntity entity : entities) {
                entries.add(entityToEntry(entity));
            }
            callback.onSuccess(entries);
        });
    }

    public LiveData<List<LeaderboardEntryEntity>> getContestStandingsLive(String contestId) {
        return entryDao.getEntriesByContestLive(contestId);
    }

    // Combined leaderboard
    public void getCombinedLeaderboard(CombinedCallback callback) {
        executor.execute(() -> {
            // Get all finalized contests
            List<LeaderboardContestEntity> finalizedContests = contestDao.getFinalizedContests();
            
            // Aggregate data by user
            Map<String, int[]> userStats = new HashMap<>(); // [totalSolves, totalPenalty, contestsCount]
            
            for (LeaderboardContestEntity contest : finalizedContests) {
                List<LeaderboardEntryEntity> entries = entryDao.getEntriesByContest(contest.getContestId());
                for (LeaderboardEntryEntity entry : entries) {
                    String username = entry.getUsername();
                    int[] stats = userStats.getOrDefault(username, new int[]{0, 0, 0});
                    stats[0] += entry.getSolveCount();
                    stats[1] += entry.getTotalPenalty();
                    stats[2] += 1;
                    userStats.put(username, stats);
                }
            }

            // Create combined entries
            List<CombinedLeaderboardEntry> combined = new ArrayList<>();
            for (Map.Entry<String, int[]> entry : userStats.entrySet()) {
                int[] stats = entry.getValue();
                combined.add(new CombinedLeaderboardEntry(
                    entry.getKey(), stats[0], stats[1], 0, stats[2]
                ));
            }

            // Sort by solves (desc), then penalty (asc)
            combined.sort((a, b) -> {
                if (a.getTotalSolves() != b.getTotalSolves()) {
                    return b.getTotalSolves() - a.getTotalSolves();
                }
                return a.getTotalPenalty() - b.getTotalPenalty();
            });

            // Assign ranks
            for (int i = 0; i < combined.size(); i++) {
                combined.get(i).setOverallRank(i + 1);
            }

            callback.onSuccess(combined);
        });
    }

    // Helper methods
    private LeaderboardContest entityToContest(LeaderboardContestEntity entity) {
        LeaderboardContest contest = new LeaderboardContest(
            entity.getContestId(),
            entity.getContestName(),
            entity.getDescription(),
            entity.getStartDate(),
            entity.getEndDate(),
            entity.getMaxProblems(),
            entity.getCreatedByAdmin()
        );
        contest.setActive(entity.isActive());
        contest.setStandingsFinalized(entity.isStandingsFinalized());
        contest.setCreatedAt(entity.getCreatedAt());

        // Keep registration state in sync with DB
        try {
            contest.setTotalParticipants(registrationDao.getRegistrationCount(entity.getContestId()));
            List<String> usernames = registrationDao.getRegisteredUsernames(entity.getContestId());
            if (usernames != null) {
                contest.setRegisteredUsers(usernames);
            }
        } catch (Exception ignored) {
        }
        return contest;
    }

    private void upsertContestsFromFirestore(QuerySnapshot snapshots) {
        if (snapshots == null) return;
        for (com.google.firebase.firestore.DocumentSnapshot doc : snapshots.getDocuments()) {
            try {
                String contestId = doc.getId();
                String contestName = doc.getString("contestName");
                String description = doc.getString("description");
                Long startDate = doc.getLong("startDate");
                Long endDate = doc.getLong("endDate");
                Long maxProblems = doc.getLong("maxProblems");
                Boolean isActive = doc.getBoolean("isActive");
                Boolean standingsFinalized = doc.getBoolean("standingsFinalized");
                String createdByAdmin = doc.getString("createdByAdmin");
                Long createdAt = doc.getLong("createdAt");

                if (contestId == null) continue;
                LeaderboardContestEntity entity = new LeaderboardContestEntity(
                        contestId,
                        contestName != null ? contestName : "",
                        description != null ? description : "",
                        startDate != null ? startDate : 0L,
                        endDate != null ? endDate : 0L,
                        maxProblems != null ? maxProblems.intValue() : 0,
                        isActive == null || isActive,
                        standingsFinalized != null && standingsFinalized,
                        createdByAdmin != null ? createdByAdmin : "admin",
                        createdAt != null ? createdAt : System.currentTimeMillis()
                );
                contestDao.insert(entity);

                // Best-effort: sync registrations for this contest
                firestore.collection(FS_CONTESTS)
                        .document(contestId)
                        .collection("registrations")
                        .get()
                        .addOnSuccessListener(regSnapshots -> executor.execute(() -> {
                            for (com.google.firebase.firestore.DocumentSnapshot regDoc : regSnapshots.getDocuments()) {
                                String username = regDoc.getId();
                                Long registeredAt = regDoc.getLong("registeredAt");
                                if (username == null) continue;
                                registrationDao.insert(new LeaderboardRegistrationEntity(
                                        contestId,
                                        username,
                                        registeredAt != null ? registeredAt : System.currentTimeMillis()
                                ));
                            }
                        }));
            } catch (Exception ignored) {
            }
        }
    }

    private void syncContestToFirestore(LeaderboardContestEntity entity) {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("contestId", entity.getContestId());
            data.put("contestName", entity.getContestName());
            data.put("description", entity.getDescription());
            data.put("startDate", entity.getStartDate());
            data.put("endDate", entity.getEndDate());
            data.put("maxProblems", entity.getMaxProblems());
            data.put("isActive", entity.isActive());
            data.put("standingsFinalized", entity.isStandingsFinalized());
            data.put("createdByAdmin", entity.getCreatedByAdmin());
            data.put("createdAt", entity.getCreatedAt());
            firestore.collection(FS_CONTESTS).document(entity.getContestId()).set(data);
        } catch (Exception ignored) {
        }
    }

    private void syncRegistrationToFirestore(String contestId, String username, long registeredAt) {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("contestId", contestId);
            data.put("username", username);
            data.put("registeredAt", registeredAt);
            firestore.collection(FS_CONTESTS)
                    .document(contestId)
                    .collection("registrations")
                    .document(username)
                    .set(data);
        } catch (Exception ignored) {
        }
    }

    private LeaderboardContestEntity contestToEntity(LeaderboardContest contest) {
        return new LeaderboardContestEntity(
            contest.getContestId(),
            contest.getContestName(),
            contest.getDescription(),
            contest.getStartDate(),
            contest.getEndDate(),
            contest.getMaxProblems(),
            contest.isActive(),
            contest.isStandingsFinalized(),
            contest.getCreatedByAdmin(),
            contest.getCreatedAt()
        );
    }

    private LeaderboardEntry entityToEntry(LeaderboardEntryEntity entity) {
        return new LeaderboardEntry(
            entity.getUsername(),
            entity.getContestId(),
            entity.getRank(),
            entity.getSolveCount(),
            entity.getTotalPenalty(),
            entity.getTotalTime()
        );
    }

    private LeaderboardEntryEntity entryToEntity(LeaderboardEntry entry) {
        return new LeaderboardEntryEntity(
            entry.getUsername(),
            entry.getContestId(),
            entry.getRank(),
            entry.getSolveCount(),
            entry.getTotalPenalty(),
            entry.getTotalTime(),
            entry.getStatus()
        );
    }

    // Callbacks
    public interface CreateCallback {
        void onSuccess();
        default void onError(String message) {}
    }

    public interface UpdateCallback {
        void onSuccess();
        default void onError(String message) {}
    }

    public interface ContestsCallback {
        void onSuccess(List<LeaderboardContest> contests);
        default void onError(String message) {}
    }

    public interface ContestCallback {
        void onSuccess(LeaderboardContest contest);
        void onError(String message);
    }

    public interface EntriesCallback {
        void onSuccess(List<LeaderboardEntry> entries);
        default void onError(String message) {}
    }

    public interface CombinedCallback {
        void onSuccess(List<CombinedLeaderboardEntry> entries);
        default void onError(String message) {}
    }

    public interface CheckCallback {
        void onResult(boolean result);
    }
}
