# Firebase Setup Guide for Contest Rating App

## Quick Setup Steps

### 1. Create Firebase Project

1. Visit [Firebase Console](https://console.firebase.google.com/)
2. Click **"Add project"** or **"Create a project"**
3. Enter project name: `Contest-Rating-App` (or your preferred name)
4. Click **Continue**
5. Disable Google Analytics (optional) or configure it
6. Click **Create project**
7. Wait for project creation to complete

### 2. Add Android App to Firebase

1. In your Firebase project dashboard, click the **Android icon** (⚙️)
2. **Register app:**
   - Android package name: `com.contestpredictor.android`
   - App nickname (optional): `Contest Rating Predictor`
   - Debug signing certificate (optional): Leave empty for now
3. Click **Register app**

### 3. Download Configuration File

1. Click **"Download google-services.json"**
2. **IMPORTANT**: Place this file in the correct location:
   ```
   Contest_Rating_Android/
   └── app/
       └── google-services.json  ← Put it here (NOT in src/)
   ```
3. Click **Next**
4. Click **Next** again (SDK already added)
5. Click **Continue to console**

### 4. Enable Cloud Messaging

1. In Firebase Console, go to **Build** → **Cloud Messaging**
2. Click **Send your first message** (you can skip this for now)
3. Note: Cloud Messaging is already enabled by default

### 5. Verify Installation

1. **Sync Gradle Files** in Android Studio:
   ```
   File → Sync Project with Gradle Files
   ```

2. **Build the project**:
   ```
   Build → Clean Project
   Build → Rebuild Project
   ```

3. **Check for errors** in the build log

### 6. Test Push Notifications

#### Option A: Using Firebase Console (Easiest)

1. Run your app on a device/emulator
2. In Firebase Console → **Engage** → **Cloud Messaging**
3. Click **"Send your first message"**
4. Fill in:
   - **Notification title**: "Test Notification"
   - **Notification text**: "Contest starting soon!"
5. Click **Next**
6. **Target**: Select your app
7. Click **Next** through remaining steps
8. Click **Review** → **Publish**

#### Option B: Using REST API

```bash
# Get your Server Key from Firebase Console → Project Settings → Cloud Messaging

curl -X POST https://fcm.googleapis.com/fcm/send \
  -H "Authorization: key=YOUR_SERVER_KEY" \
  -H "Content-Type: application/json" \
  -d '{
    "to": "/topics/all_contests",
    "notification": {
      "title": "Upcoming Contest",
      "body": "Codeforces Round starts in 1 hour!"
    },
    "data": {
      "contest_id": "1234",
      "contest_name": "Codeforces Round #XXX",
      "start_time": "2026-01-01 18:00:00"
    }
  }'
```

---

## Configuration Details

### google-services.json Structure

Your downloaded file should look like this:

```json
{
  "project_info": {
    "project_number": "123456789012",
    "project_id": "contest-rating-app",
    "storage_bucket": "contest-rating-app.appspot.com"
  },
  "client": [
    {
      "client_info": {
        "mobilesdk_app_id": "1:123456789012:android:abc123def456",
        "android_client_info": {
          "package_name": "com.contestpredictor.android"
        }
      },
      "api_key": [
        {
          "current_key": "AIza..."
        }
      ]
    }
  ],
  "configuration_version": "1"
}
```

### Build.gradle Configuration (Already Added)

The following has already been added to your project:

**Root build.gradle:**
```gradle
plugins {
    id 'com.google.gms.google-services' version '4.4.0' apply false
}
```

**App build.gradle:**
```gradle
plugins {
    id 'com.android.application'
    id 'com.google.gms.google-services'  // Applied here
}

dependencies {
    implementation platform('com.google.firebase:firebase-bom:32.7.0')
    implementation 'com.google.firebase:firebase-messaging'
    implementation 'com.google.firebase:firebase-analytics'
}
```

---

## Topic Subscriptions

The app automatically subscribes to these topics:

| Topic | Purpose |
|-------|---------|
| `all_contests` | All contest notifications |
| `rated_contests` | Only rated contest notifications |
| `contest_reminders` | Reminders before contest starts |

### Subscribe/Unsubscribe Programmatically

```java
// Subscribe
NotificationHelper.subscribeToTopic("all_contests");

// Unsubscribe
NotificationHelper.unsubscribeFromTopic("all_contests");

// Subscribe to all default topics
NotificationHelper.subscribeToDefaultTopics();
```

---

## Notification Permissions

### Android 13+ (API 33+)

The app will request notification permission at runtime. Users must grant this permission to receive notifications.

**Manifest declaration (already added):**
```xml
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
```

**Runtime permission request (add to your activity):**
```java
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
    if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED) {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
    }
}
```

---

## Troubleshooting

### Issue: "google-services.json not found"

**Solution:**
1. Ensure file is in `app/` directory, NOT `app/src/`
2. File name must be exactly `google-services.json` (no extra extensions)
3. Sync Gradle files after adding

### Issue: "Default FirebaseApp is not initialized"

**Solution:**
1. Check that google-services plugin is applied in app/build.gradle
2. Verify package name matches in google-services.json
3. Clean and rebuild project

### Issue: Notifications not received

**Solutions:**
1. Check notification permission is granted (Android 13+)
2. Verify app is subscribed to topic
3. Check that notifications are enabled in PreferencesManager
4. Ensure app is running or in background (not force-stopped)
5. Check device's Do Not Disturb settings

### Issue: Build fails with "Failed to resolve: firebase-*"

**Solution:**
1. Check internet connection
2. Add Google Maven repository (already added):
   ```gradle
   repositories {
       google()
       mavenCentral()
   }
   ```
3. Update gradle plugin version

---

## Security Best Practices

### ⚠️ Important

1. **Never commit google-services.json to public repositories**
   
   Add to `.gitignore`:
   ```
   # Firebase
   google-services.json
   ```

2. **Use environment variables for sensitive data**

3. **Implement server-side validation** for FCM tokens

4. **Use Firebase App Check** for production apps

5. **Restrict API keys** in Firebase Console

---

## Testing Notifications

### 1. Check FCM Token

Add this to your activity to see the token:

```java
NotificationHelper.getCurrentToken(this, token -> {
    Log.d("FCM Token", token);
    // Copy this token for testing
});
```

### 2. Send Test Notification Using Token

```bash
curl -X POST https://fcm.googleapis.com/fcm/send \
  -H "Authorization: key=YOUR_SERVER_KEY" \
  -H "Content-Type: application/json" \
  -d '{
    "to": "YOUR_DEVICE_FCM_TOKEN",
    "notification": {
      "title": "Direct Test",
      "body": "This is a test notification"
    }
  }'
```

### 3. Enable Debug Logging

In your AndroidManifest.xml, add:

```xml
<application>
    <meta-data
        android:name="firebase_messaging_auto_init_enabled"
        android:value="true" />
    <meta-data
        android:name="firebase_analytics_collection_enabled"
        android:value="true" />
</application>
```

---

## Advanced Features (Optional)

### 1. Analytics Integration

```java
FirebaseAnalytics analytics = FirebaseAnalytics.getInstance(this);
Bundle bundle = new Bundle();
bundle.putString("contest_id", "1234");
analytics.logEvent("contest_notification_received", bundle);
```

### 2. Custom Notification Sounds

```java
Uri soundUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.notification_sound);
notificationBuilder.setSound(soundUri);
```

### 3. Notification Actions

```java
Intent actionIntent = new Intent(this, ContestDetailsActivity.class);
PendingIntent actionPendingIntent = PendingIntent.getActivity(...);

notificationBuilder.addAction(
    R.drawable.ic_view,
    "View Contest",
    actionPendingIntent
);
```

---

## Server-Side Implementation (Optional)

### Node.js Example (Firebase Admin SDK)

```javascript
const admin = require('firebase-admin');
const serviceAccount = require('./serviceAccountKey.json');

admin.initializeApp({
  credential: admin.credential.cert(serviceAccount)
});

// Send to topic
admin.messaging().send({
  topic: 'all_contests',
  notification: {
    title: 'Contest Starting Soon!',
    body: 'Codeforces Round #XXX starts in 1 hour'
  },
  data: {
    contest_id: '1234',
    contest_name: 'Codeforces Round #XXX',
    start_time: '2026-01-01 18:00:00'
  }
});
```

---

## Resources

- [Firebase Android Setup](https://firebase.google.com/docs/android/setup)
- [Cloud Messaging Documentation](https://firebase.google.com/docs/cloud-messaging)
- [FCM REST API Reference](https://firebase.google.com/docs/cloud-messaging/http-server-ref)
- [Notification Best Practices](https://developer.android.com/design/patterns/notifications)

---

## Quick Reference

| Action | Method |
|--------|--------|
| Get FCM Token | `NotificationHelper.getCurrentToken()` |
| Subscribe to topic | `NotificationHelper.subscribeToTopic()` |
| Enable notifications | `PreferencesManager.setNotificationEnabled(true)` |
| Check if enabled | `PreferencesManager.isNotificationEnabled()` |

---

*Last Updated: January 1, 2026*
