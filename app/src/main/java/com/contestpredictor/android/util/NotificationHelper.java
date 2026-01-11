package com.contestpredictor.android.util;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;

/**
 * Helper class for Firebase Cloud Messaging operations
 */
public class NotificationHelper {
    
    private static final String TAG = "NotificationHelper";
    
    /**
     * Subscribe to a topic for receiving notifications
     */
    public static void subscribeToTopic(String topic) {
        FirebaseMessaging.getInstance().subscribeToTopic(topic)
                .addOnCompleteListener(task -> {
                    String msg = "Subscribed to " + topic;
                    if (!task.isSuccessful()) {
                        msg = "Failed to subscribe to " + topic;
                    }
                    Log.d(TAG, msg);
                });
    }
    
    /**
     * Unsubscribe from a topic
     */
    public static void unsubscribeFromTopic(String topic) {
        FirebaseMessaging.getInstance().unsubscribeFromTopic(topic)
                .addOnCompleteListener(task -> {
                    String msg = "Unsubscribed from " + topic;
                    if (!task.isSuccessful()) {
                        msg = "Failed to unsubscribe from " + topic;
                    }
                    Log.d(TAG, msg);
                });
    }
    
    /**
     * Get the current FCM token
     */
    public static void getCurrentToken(Context context, TokenCallback callback) {
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        Log.w(TAG, "Fetching FCM registration token failed", task.getException());
                        callback.onTokenReceived(null);
                        return;
                    }
                    
                    // Get new FCM registration token
                    String token = task.getResult();
                    Log.d(TAG, "FCM Token: " + token);
                    
                    // Save to preferences
                    PreferencesManager.getInstance(context).setFcmToken(token);
                    
                    callback.onTokenReceived(token);
                });
    }
    
    /**
     * Subscribe to default topics (all contests, rated contests, etc.)
     */
    public static void subscribeToDefaultTopics() {
        subscribeToTopic("all_contests");
        subscribeToTopic("rated_contests");
        subscribeToTopic("contest_reminders");
    }
    
    /**
     * Unsubscribe from all topics
     */
    public static void unsubscribeFromAllTopics() {
        unsubscribeFromTopic("all_contests");
        unsubscribeFromTopic("rated_contests");
        unsubscribeFromTopic("contest_reminders");
    }
    
    /**
     * Callback interface for token retrieval
     */
    public interface TokenCallback {
        void onTokenReceived(String token);
    }
}
