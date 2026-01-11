package com.contestpredictor.android.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

import com.contestpredictor.android.R;
import com.contestpredictor.android.ui.RatingPredictorActivity;
import com.contestpredictor.android.util.PreferencesManager;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

/**
 * Firebase Cloud Messaging Service for handling push notifications
 */
public class ContestNotificationService extends FirebaseMessagingService {
    
    private static final String TAG = "FCMService";
    private static final String CHANNEL_ID = "contest_notifications";
    private static final String CHANNEL_NAME = "Contest Notifications";
    
    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        
        Log.d(TAG, "From: " + remoteMessage.getFrom());
        
        // Check if message contains a notification payload
        if (remoteMessage.getNotification() != null) {
            String title = remoteMessage.getNotification().getTitle();
            String body = remoteMessage.getNotification().getBody();
            
            Log.d(TAG, "Notification Title: " + title);
            Log.d(TAG, "Notification Body: " + body);
            
            sendNotification(title, body);
        }
        
        // Check if message contains a data payload
        if (!remoteMessage.getData().isEmpty()) {
            Log.d(TAG, "Message data payload: " + remoteMessage.getData());
            handleDataMessage(remoteMessage);
        }
    }
    
    @Override
    public void onNewToken(@NonNull String token) {
        super.onNewToken(token);
        Log.d(TAG, "Refreshed token: " + token);
        
        // Save the token to SharedPreferences
        PreferencesManager.getInstance(this).setFcmToken(token);
        
        // Send token to your server if needed
        sendRegistrationToServer(token);
    }
    
    /**
     * Handle data messages for custom processing
     */
    private void handleDataMessage(RemoteMessage remoteMessage) {
        String contestId = remoteMessage.getData().get("contest_id");
        String contestName = remoteMessage.getData().get("contest_name");
        String startTime = remoteMessage.getData().get("start_time");
        
        if (contestName != null && startTime != null) {
            String message = "Contest: " + contestName + "\nStarts at: " + startTime;
            sendNotification("Upcoming Contest", message);
        }
    }
    
    /**
     * Create and show a notification
     */
    private void sendNotification(String title, String messageBody) {
        // Check if notifications are enabled
        PreferencesManager preferencesManager = PreferencesManager.getInstance(this);
        if (!preferencesManager.isNotificationEnabled()) {
            return;
        }
        
        Intent intent = new Intent(this, RatingPredictorActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_ONE_SHOT | PendingIntent.FLAG_IMMUTABLE
        );
        
        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        
        NotificationCompat.Builder notificationBuilder =
                new NotificationCompat.Builder(this, CHANNEL_ID)
                        .setSmallIcon(R.mipmap.ic_launcher)
                        .setContentTitle(title)
                        .setContentText(messageBody)
                        .setAutoCancel(true)
                        .setSound(defaultSoundUri)
                        .setContentIntent(pendingIntent)
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setStyle(new NotificationCompat.BigTextStyle()
                                .bigText(messageBody));
        
        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        
        // Create notification channel for Android O and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Notifications for upcoming programming contests");
            notificationManager.createNotificationChannel(channel);
        }
        
        notificationManager.notify(0, notificationBuilder.build());
    }
    
    /**
     * Send FCM token to your backend server
     */
    private void sendRegistrationToServer(String token) {
        // TODO: Implement this method to send token to your server
        // This can be used to send targeted notifications to specific users
        Log.d(TAG, "Sending token to server: " + token);
    }
}
