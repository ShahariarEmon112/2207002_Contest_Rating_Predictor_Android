package com.contestpredictor.android.util;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * SharedPreferences manager for user authentication and app settings
 */
public class PreferencesManager {
    
    private static final String PREF_NAME = "ContestRatingPrefs";
    private static final String KEY_USER_HANDLE = "user_handle";
    private static final String KEY_USER_RATING = "user_rating";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";
    private static final String KEY_AUTH_TOKEN = "auth_token";
    private static final String KEY_LAST_SYNC_TIME = "last_sync_time";
    private static final String KEY_NOTIFICATION_ENABLED = "notification_enabled";
    private static final String KEY_OFFLINE_MODE = "offline_mode";
    private static final String KEY_THEME_MODE = "theme_mode";
    private static final String KEY_FCM_TOKEN = "fcm_token";
    private static final String KEY_ADMIN_LOGGED_IN = "admin_logged_in";
    
    private final SharedPreferences preferences;
    private static PreferencesManager instance;
    
    public PreferencesManager(Context context) {
        preferences = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }
    
    /**
     * Singleton instance
     */
    public static synchronized PreferencesManager getInstance(Context context) {
        if (instance == null) {
            instance = new PreferencesManager(context);
        }
        return instance;
    }
    
    // Authentication methods
    public void setLoggedIn(boolean isLoggedIn) {
        preferences.edit().putBoolean(KEY_IS_LOGGED_IN, isLoggedIn).apply();
    }
    
    public boolean isLoggedIn() {
        return preferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }
    
    public void setUserHandle(String handle) {
        preferences.edit().putString(KEY_USER_HANDLE, handle).apply();
    }
    
    public String getUserHandle() {
        return preferences.getString(KEY_USER_HANDLE, null);
    }
    
    public void setUserRating(int rating) {
        preferences.edit().putInt(KEY_USER_RATING, rating).apply();
    }
    
    public int getUserRating() {
        return preferences.getInt(KEY_USER_RATING, 0);
    }
    
    public void setAuthToken(String token) {
        preferences.edit().putString(KEY_AUTH_TOKEN, token).apply();
    }
    
    public String getAuthToken() {
        return preferences.getString(KEY_AUTH_TOKEN, null);
    }
    
    // Sync and cache methods
    public void setLastSyncTime(long timestamp) {
        preferences.edit().putLong(KEY_LAST_SYNC_TIME, timestamp).apply();
    }
    
    public long getLastSyncTime() {
        return preferences.getLong(KEY_LAST_SYNC_TIME, 0);
    }
    
    // Notification settings
    public void setNotificationEnabled(boolean enabled) {
        preferences.edit().putBoolean(KEY_NOTIFICATION_ENABLED, enabled).apply();
    }
    
    public boolean isNotificationEnabled() {
        return preferences.getBoolean(KEY_NOTIFICATION_ENABLED, true);
    }
    
    // Offline mode
    public void setOfflineMode(boolean enabled) {
        preferences.edit().putBoolean(KEY_OFFLINE_MODE, enabled).apply();
    }
    
    public boolean isOfflineMode() {
        return preferences.getBoolean(KEY_OFFLINE_MODE, false);
    }
    
    // Theme settings
    public void setThemeMode(String themeMode) {
        preferences.edit().putString(KEY_THEME_MODE, themeMode).apply();
    }
    
    public String getThemeMode() {
        return preferences.getString(KEY_THEME_MODE, "system");
    }
    
    // FCM Token
    public void setFcmToken(String token) {
        preferences.edit().putString(KEY_FCM_TOKEN, token).apply();
    }
    
    public String getFcmToken() {
        return preferences.getString(KEY_FCM_TOKEN, null);
    }
    
    // Admin authentication methods
    public void setAdminLoggedIn(boolean isLoggedIn) {
        preferences.edit().putBoolean(KEY_ADMIN_LOGGED_IN, isLoggedIn).apply();
    }
    
    public boolean isAdminLoggedIn() {
        return preferences.getBoolean(KEY_ADMIN_LOGGED_IN, false);
    }
    
    /**
     * Clear all user data (logout)
     */
    public void clearUserData() {
        preferences.edit()
                .remove(KEY_USER_HANDLE)
                .remove(KEY_USER_RATING)
                .remove(KEY_IS_LOGGED_IN)
                .remove(KEY_AUTH_TOKEN)
                .apply();
    }
    
    /**
     * Clear all preferences
     */
    public void clearAll() {
        preferences.edit().clear().apply();
    }
}
