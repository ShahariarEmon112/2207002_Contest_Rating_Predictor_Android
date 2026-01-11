# Contest Rating Predictor - Android App

## Complete Setup & Run Guide

### Project Structure
Your Android app has been created in: `Contest_Rating_Android/`

```
Contest_Rating_Android/
├── app/
│   ├── build.gradle (dependencies configuration)
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   ├── java/com/contestpredictor/android/
│   │   │   ├── model/
│   │   │   │   └── Contestant.java (data model)
│   │   │   ├── util/
│   │   │   │   └── ContestantRatingPredictor.java (rating algorithm)
│   │   │   ├── network/
│   │   │   │   ├── CodeforcesApiService.java (Retrofit API)
│   │   │   │   ├── CodeforcesResponse.java (API response model)
│   │   │   │   └── RetrofitClient.java (HTTP client)
│   │   │   ├── repository/
│   │   │   │   └── ContestRepository.java (data layer)
│   │   │   ├── viewmodel/
│   │   │   │   └── RatingViewModel.java (MVVM ViewModel)
│   │   │   └── ui/
│   │   │       ├── RatingPredictorActivity.java (main screen)
│   │   │       └── adapter/
│   │   │           └── ContestantAdapter.java (RecyclerView adapter)
│   │   └── res/
│   │       ├── layout/
│   │       │   ├── activity_rating_predictor.xml
│   │       │   └── item_contestant.xml
│   │       └── values/
│   │           ├── strings.xml
│   │           ├── colors.xml
│   │           └── themes.xml
├── build.gradle (project-level)
├── settings.gradle
└── gradle.properties
```

---

## Step-by-Step: How to Run the App

### Step 1: Open Project in Android Studio

1. **Launch Android Studio** on your desktop
2. Click **"Open"** (or File → Open)
3. Navigate to and select the folder:
   ```
   C:\Users\Shahariar Emon\OneDrive\Desktop\2207002_Contest_rating_predictor\Contest_Rating_Android
   ```
4. Click **"OK"**
5. Wait for Android Studio to:
   - Index the project
   - Download Gradle dependencies (first time only, takes 2-5 minutes)
   - Sync the project

### Step 2: Install Required Components (If Prompted)

Android Studio may prompt you to install:
- **Android SDK** (API 34 recommended)
- **Build Tools**
- **Gradle** (will auto-download)

Click **"Install"** or **"Accept"** when prompted.

### Step 3: Create or Connect a Virtual Device (Emulator)

**Option A: Use Android Emulator (No Physical Device)**

1. Click the **Device Manager** icon (phone icon in toolbar)
2. Click **"Create Device"**
3. Select a device (e.g., **Pixel 6**)
4. Choose a system image (e.g., **API 34 - Android 14.0**)
   - If not installed, click **"Download"** next to the system image
5. Click **"Finish"**
6. Your emulator will appear in the device dropdown

**Option B: Use Physical Android Device**

1. Enable **Developer Options** on your Android phone:
   - Go to Settings → About Phone
   - Tap **"Build Number"** 7 times
2. Enable **USB Debugging**:
   - Settings → Developer Options → USB Debugging (ON)
3. Connect your phone via USB cable
4. Allow USB debugging when prompted on your phone
5. Your device will appear in Android Studio's device dropdown

### Step 4: Run the App

1. Select your device from the **device dropdown** (top toolbar)
2. Click the **green "Run" button** (▶️) or press **Shift+F10**
3. Wait for the build to complete (1-3 minutes first time)
4. The app will automatically install and launch on your device/emulator

---

## App Features & Usage

### Main Screen Components

1. **Limit Input Field**: Enter number of contestants to fetch (1-1000)
2. **Fetch Button**: Downloads contestant data from Codeforces API
3. **Predict Button**: Recalculates ratings with current data
4. **Clear Button**: Removes all contestant data
5. **Statistics Panel**: Shows total contestants, avg delta, max gain/loss
6. **Contestant List**: Scrollable list with editable fields

### How to Use

1. **Fetch Contestants**:
   - Enter a number (e.g., 100) in the Limit field
   - Tap "Fetch"
   - Wait for API to load contestants (requires internet)

2. **Edit Contest Data**:
   - Tap on **Problems Solved** or **Penalty** fields in any contestant card
   - Type new values
   - Rankings and ratings auto-recalculate after 0.5 seconds

3. **View Results**:
   - **Green delta** = rating increase
   - **Red delta** = rating decrease
   - **Gray delta** = no change
   - Scroll through the list to see all contestants

4. **Refresh Data**:
   - Pull down on the list to refresh (swipe gesture)
   - Or tap "Fetch" again with a new limit

---

## Architecture Overview

### MVVM Pattern (Model-View-ViewModel)

- **Model**: `Contestant.java` - Data structure
- **View**: `RatingPredictorActivity.java` + XML layouts - UI layer
- **ViewModel**: `RatingViewModel.java` - Business logic & state management
- **Repository**: `ContestRepository.java` - Data fetching
- **Network**: Retrofit API service for Codeforces

### Key Technologies

- **Retrofit 2.9.0**: REST API client for Codeforces API
- **Gson**: JSON parsing
- **AndroidX Lifecycle**: LiveData & ViewModel
- **RecyclerView**: Efficient list display
- **Material Design**: Modern UI components

### Rating Algorithm (AtCoder-Style)

Performance = avgRating + 400 × log₂(totalParticipants / rank)
Delta = (Performance - OldRating) × adjustmentFactor
NewRating = OldRating + Delta

---

## Troubleshooting

### Problem: Gradle Sync Failed
**Solution**: 
- Check internet connection
- File → Invalidate Caches → Restart
- Ensure Android Studio is up-to-date

### Problem: App Crashes on Launch
**Solution**:
- Check Logcat (bottom panel) for error messages
- Verify internet permission in AndroidManifest.xml
- Ensure device has internet connection

### Problem: "Unable to Resolve Dependency"
**Solution**:
- File → Settings → Build, Execution, Deployment → Gradle
- Ensure "Use Gradle from" is set to "gradle-wrapper.properties"
- Click "Sync Now"

### Problem: Emulator is Slow
**Solution**:
- Use a physical device instead
- Enable hardware acceleration (Intel HAXM / AMD-V)
- Reduce emulator RAM in AVD settings

### Problem: API Returns No Data
**Solution**:
- Check device internet connection
- Verify Codeforces API is accessible: https://codeforces.com/api/user.ratedList?activeOnly=true
- Check Logcat for network errors

---

## Differences from Desktop App

| Feature | Desktop (JavaFX) | Android |
|---------|------------------|---------|
| UI Framework | JavaFX FXML | Android XML Layouts |
| List Component | TableView | RecyclerView |
| Threading | Platform.runLater() | runOnUiThread() / LiveData |
| Navigation | Scene switching | Activity/Fragment |
| Data Binding | FXML @FXML | findViewById() / ViewBinding |
| State Management | ObservableList | LiveData + ViewModel |

---

## Next Steps (Optional Enhancements)

1. **Add Search/Filter**: Filter contestants by handle or rating range
2. **Save State**: Use Room database to persist data
3. **Export Results**: Share or save contestant list as CSV
4. **Multiple Contests**: Support different contest types
5. **Dark Theme**: Add night mode support
6. **Animations**: Add smooth transitions and animations

---

## Building APK for Distribution

To create an installable APK:

1. In Android Studio: **Build → Build Bundle(s) / APK(s) → Build APK(s)**
2. Wait for build to complete
3. Click **"locate"** in the notification to find the APK
4. APK location: `Contest_Rating_Android/app/build/outputs/apk/debug/app-debug.apk`
5. Transfer this APK to any Android device to install

---

## Support

For questions or issues with the Android app:
1. Check Logcat for error messages (View → Tool Windows → Logcat)
2. Verify all dependencies in `app/build.gradle`
3. Ensure minimum SDK version (21) is met by your device

**Congratulations! Your Android app is ready to use! 🎉**
