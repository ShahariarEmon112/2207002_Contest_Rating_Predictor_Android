package com.contestpredictor.android.repository;

import android.content.Context;
import com.contestpredictor.android.database.*;
import com.contestpredictor.android.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Repository for User operations
 */
public class UserRepository {
    private static UserRepository instance;
    private UserDao userDao;
    private ExecutorService executor;
    private User currentUser;

    private UserRepository(Context context) {
        AppDatabase database = AppDatabase.getInstance(context);
        userDao = database.userDao();
        executor = Executors.newSingleThreadExecutor();
        initializeDefaultUsers();
    }

    public static synchronized UserRepository getInstance(Context context) {
        if (instance == null) {
            instance = new UserRepository(context.getApplicationContext());
        }
        return instance;
    }

    private void initializeDefaultUsers() {
        executor.execute(() -> {
            if (userDao.getUserCount() == 0) {
                // Create default users similar to JavaFX version
                String[][] defaultUsers = {
                    {"user001", "pass001", "1200", "15", "Alex Johnson"},
                    {"user002", "pass002", "1450", "22", "Sarah Williams"},
                    {"user003", "pass003", "980", "8", "Michael Chen"},
                    {"user004", "pass004", "1650", "35", "Emily Davis"},
                    {"user005", "pass005", "1100", "12", "David Martinez"},
                    {"user006", "pass006", "1820", "48", "Jessica Brown"},
                    {"user007", "pass007", "750", "5", "Christopher Lee"},
                    {"user008", "pass008", "1550", "28", "Amanda Taylor"},
                    {"user009", "pass009", "1380", "19", "Daniel Garcia"},
                    {"user010", "pass010", "1920", "55", "Jennifer Wilson"},
                    {"shahariar", "123", "1500", "25", "Shahariar Emon"}
                };

                for (String[] userData : defaultUsers) {
                    UserEntity user = new UserEntity(
                        userData[0], userData[1],
                        Integer.parseInt(userData[2]),
                        Integer.parseInt(userData[3]),
                        userData[4]
                    );
                    userDao.insert(user);
                }
            }
        });
    }

    public void authenticate(String username, String password, AuthCallback callback) {
        executor.execute(() -> {
            UserEntity userEntity = userDao.authenticate(username, password);
            if (userEntity != null) {
                currentUser = entityToModel(userEntity);
                callback.onSuccess(currentUser);
            } else {
                callback.onError("Invalid username or password");
            }
        });
    }

    public void register(String username, String password, String fullName, RegisterCallback callback) {
        executor.execute(() -> {
            UserEntity existing = userDao.getUserByUsername(username);
            if (existing != null) {
                callback.onError("Username already exists");
                return;
            }

            UserEntity newUser = new UserEntity(username, password, 1000, 0, fullName);
            userDao.insert(newUser);
            currentUser = entityToModel(newUser);
            callback.onSuccess(currentUser);
        });
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public void updateUser(User user, UpdateCallback callback) {
        executor.execute(() -> {
            UserEntity entity = modelToEntity(user);
            userDao.update(entity);
            currentUser = user;
            callback.onSuccess();
        });
    }

    public void logout() {
        currentUser = null;
    }

    public void getAllUsers(UsersCallback callback) {
        executor.execute(() -> {
            List<UserEntity> entities = userDao.getAllUsers();
            List<User> users = new ArrayList<>();
            for (UserEntity entity : entities) {
                users.add(entityToModel(entity));
            }
            callback.onSuccess(users);
        });
    }

    private User entityToModel(UserEntity entity) {
        User user = new User(
            entity.getUsername(),
            entity.getPassword(),
            entity.getCurrentRating(),
            entity.getContestsParticipated(),
            entity.getFullName()
        );
        // Parse rating history from JSON string
        String historyJson = entity.getRatingHistory();
        if (historyJson != null && !historyJson.isEmpty()) {
            historyJson = historyJson.replace("[", "").replace("]", "");
            if (!historyJson.isEmpty()) {
                String[] ratings = historyJson.split(",");
                List<Integer> history = new ArrayList<>();
                for (String rating : ratings) {
                    try {
                        history.add(Integer.parseInt(rating.trim()));
                    } catch (NumberFormatException e) {
                        // Skip invalid entries
                    }
                }
                user.setRatingHistory(history);
            }
        }
        return user;
    }

    private UserEntity modelToEntity(User user) {
        UserEntity entity = new UserEntity(
            user.getUsername(),
            user.getPassword(),
            user.getCurrentRating(),
            user.getContestsParticipated(),
            user.getFullName()
        );
        // Convert rating history to JSON string
        StringBuilder historyJson = new StringBuilder("[");
        List<Integer> history = user.getRatingHistory();
        for (int i = 0; i < history.size(); i++) {
            historyJson.append(history.get(i));
            if (i < history.size() - 1) {
                historyJson.append(",");
            }
        }
        historyJson.append("]");
        entity.setRatingHistory(historyJson.toString());
        return entity;
    }

    // Callbacks
    public interface AuthCallback {
        void onSuccess(User user);
        void onError(String message);
    }

    public interface RegisterCallback {
        void onSuccess(User user);
        void onError(String message);
    }

    public interface UpdateCallback {
        void onSuccess();
    }

    public interface UsersCallback {
        void onSuccess(List<User> users);
    }
}
