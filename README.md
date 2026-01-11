# Contest Rating Predictor - Android App

A complete Android port of the Contest Rating Predictor desktop application. Fetch contestants from Codeforces API and predict rating changes using the AtCoder-style ranking algorithm.

## 🚀 Quick Start

1. Open this folder in **Android Studio**
2. Wait for Gradle sync to complete
3. Click **Run** (▶️) button
4. Select emulator or connected device
5. Done! 🎉

## 📱 Features

- ✅ Fetch contestants from Codeforces API
- ✅ Real-time rating predictions with AtCoder algorithm
- ✅ Editable contest data (problems solved, penalty)
- ✅ Dynamic rank recalculation
- ✅ Color-coded delta display (green +, red -)
- ✅ Statistics panel (total, avg, max gain/loss)
- ✅ Swipe-to-refresh support
- ✅ Material Design UI

## 🏗️ Architecture

**MVVM Pattern** (Model-View-ViewModel)
- Model: Data classes (`Contestant`)
- View: Activity + XML layouts
- ViewModel: Business logic with LiveData
- Repository: API data fetching

**Technologies:**
- Retrofit 2.9.0 (API client)
- Gson (JSON parsing)
- AndroidX Lifecycle (LiveData/ViewModel)
- RecyclerView (efficient lists)
- Material Components

## 📂 Project Structure

```
app/src/main/
├── java/com/contestpredictor/android/
│   ├── model/          # Data models
│   ├── util/           # Rating algorithm
│   ├── network/        # API service
│   ├── repository/     # Data layer
│   ├── viewmodel/      # Business logic
│   └── ui/             # Activities & adapters
└── res/
    ├── layout/         # UI layouts
    ├── values/         # Strings, colors, themes
    └── mipmap/         # App icons
```

## 🎯 How to Use

1. **Fetch**: Enter limit (1-1000), tap "Fetch"
2. **Edit**: Tap problems/penalty fields to modify
3. **Watch**: Ratings auto-recalculate
4. **Predict**: Tap "Predict" to force recalculation
5. **Clear**: Tap "Clear" to reset data

## 📋 Requirements

- Android Studio (latest version)
- Android SDK API 21+ (Android 5.0+)
- Internet connection (for API calls)

## 🔧 Building APK

**Debug APK:**
```
Build → Build Bundle(s) / APK(s) → Build APK(s)
```
Output: `app/build/outputs/apk/debug/app-debug.apk`

## 📖 Documentation

- [Quick Start Guide](QUICK_START_GUIDE.md) - Fast setup
- [Complete Setup Guide](ANDROID_SETUP_GUIDE.md) - Detailed instructions

## 🔄 Desktop vs Android

| Component | Desktop | Android |
|-----------|---------|---------|
| UI | JavaFX TableView | RecyclerView |
| Threading | Platform.runLater | LiveData/runOnUiThread |
| Data | ObservableList | LiveData<List> |
| Network | HttpURLConnection | Retrofit |

## 🐛 Troubleshooting

**Gradle issues:** File → Invalidate Caches → Restart  
**No device:** Tools → Device Manager → Create Device  
**API errors:** Check Logcat, verify internet connection

## 📄 License

Same as desktop version

## 🎉 Success!

Your complete Android app is ready. Just open in Android Studio and run! All 27 files have been created with proper configuration.
