# Quick Build & Test Guide

## 🔧 Building the Project

### Prerequisites
- **JDK 11 or higher** (JDK 17 recommended)
- Android Studio (latest version)
- Android SDK

### Build Steps

1. **Open Project in Android Studio**
   ```
   File → Open → Select Contest_Rating_Android folder
   ```

2. **Sync Gradle Files**
   ```
   File → Sync Project with Gradle Files
   ```

3. **Build the Project**
   ```
   Build → Make Project (Ctrl+F9 / Cmd+F9)
   ```

4. **Run on Device/Emulator**
   ```
   Run → Run 'app' (Shift+F10 / Ctrl+R)
   ```

### If You Get JVM Version Error

**Error**: `Dependency requires at least JVM runtime version 11`

**Solution Options:**

#### Option 1: Update Gradle JDK (Recommended)
1. Open Android Studio Settings
   - Windows/Linux: `File → Settings`
   - Mac: `Android Studio → Preferences`
2. Navigate to: `Build, Execution, Deployment → Build Tools → Gradle`
3. Change "Gradle JDK" to version 11 or higher
4. Click "Apply" and "OK"
5. Sync project again

#### Option 2: Install JDK 17
1. Download JDK 17 from: https://adoptium.net/
2. Install it
3. Update JAVA_HOME environment variable
4. Restart Android Studio

## 🧪 Testing Admin Login

### Test 1: Default Admin Login
```
Steps:
1. Launch app
2. Click "Admin Login" button
3. Enter:
   - Username: admin
   - Password: admin123
4. Click "Login"

Expected Result: ✅
- Success message appears
- Redirected to Admin Dashboard
```

### Test 2: Register New Admin
```
Steps:
1. Launch app
2. Click "Admin Login"
3. Click "Don't have an admin account? Register here"
4. Fill the form:
   - Username: testadmin
   - Full Name: Test Administrator
   - Password: test123456
   - Confirm Password: test123456
5. Click "Register Admin"

Expected Result: ✅
- Success message appears
- Automatically logged in
- Redirected to Admin Dashboard
```

### Test 3: Invalid Login
```
Steps:
1. Launch app
2. Click "Admin Login"
3. Enter:
   - Username: wronguser
   - Password: wrongpass
4. Click "Login"

Expected Result: ✅
- Error message: "Invalid admin credentials"
- Password field cleared
- Focus returned to password field
```

### Test 4: Duplicate Username Prevention
```
Steps:
1. Go to Admin Registration
2. Try to register with username: admin
3. Click "Register Admin"

Expected Result: ✅
- Error message: "Username already exists"
- Registration fails
```

### Test 5: Password Validation
```
Steps:
1. Go to Admin Registration
2. Enter password: "123" (less than 6 characters)
3. Try to submit

Expected Result: ✅
- Error message: "Password must be at least 6 characters"
- Registration blocked
```

### Test 6: Password Mismatch
```
Steps:
1. Go to Admin Registration
2. Password: "password123"
3. Confirm Password: "password456"
4. Try to submit

Expected Result: ✅
- Error message: "Passwords do not match"
- Registration blocked
```

### Test 7: Session Persistence
```
Steps:
1. Login as admin
2. Close app completely
3. Reopen app
4. Click "Admin Login"

Expected Result: ✅
- Automatically redirected to Admin Dashboard
- No need to login again
```

## 📱 Testing User Interface

### Admin Login Screen
- ✅ Username field visible
- ✅ Password field visible with toggle
- ✅ Login button enabled
- ✅ Registration link clickable
- ✅ Progress bar shows during authentication
- ✅ Material Design styling applied

### Admin Registration Screen
- ✅ Username field
- ✅ Full Name field
- ✅ Password field with toggle
- ✅ Confirm Password field with toggle
- ✅ Register button
- ✅ Back to Login link
- ✅ Progress bar during registration

## 🐛 Common Issues & Solutions

### Issue 1: App Crashes on Login
**Cause**: Database not initialized
**Solution**: 
- Clean project: `Build → Clean Project`
- Rebuild: `Build → Rebuild Project`
- Uninstall app from device/emulator
- Run again

### Issue 2: "Invalid admin credentials" for default admin
**Cause**: Database not created or corrupted
**Solution**:
1. Uninstall app from device
2. Clear app data: `Settings → Apps → Contest Rating Predictor → Clear Data`
3. Reinstall and run again

### Issue 3: Registration doesn't work
**Cause**: Database write permission issues
**Solution**:
- Check Android permissions in manifest
- Verify Room database configuration
- Check app logs for errors

### Issue 4: Can't click on UI elements
**Cause**: View IDs mismatch
**Solution**:
- Clean project
- Sync Gradle
- Invalidate Caches: `File → Invalidate Caches / Restart`

## 📊 Database Inspection

### View Admin Data
1. Open Android Studio
2. Go to `View → Tool Windows → App Inspection`
3. Run app on emulator/device
4. Select "Database Inspector"
5. Expand "admins" table
6. View all registered admins

### Manual Database Reset
```kotlin
// Run this in App Inspection or debug console
AppDatabase.getInstance(context).clearAllTables()
```

## 🔍 Debug Logs

Add this to see authentication logs:
```java
// In AdminRepository.authenticate()
Log.d("AdminAuth", "Authenticating user: " + username);
Log.d("AdminAuth", "Result: " + (adminEntity != null ? "Success" : "Failed"));
```

View logs in Android Studio:
```
View → Tool Windows → Logcat
Filter by "AdminAuth"
```

## ✅ Verification Checklist

Before deploying, verify:
- [ ] Default admin account works (admin/admin123)
- [ ] New admin registration works
- [ ] Duplicate username prevention works
- [ ] Password validation works (min 6 chars)
- [ ] Password mismatch detection works
- [ ] Login session persists after app restart
- [ ] Logout clears session properly
- [ ] UI is responsive and styled correctly
- [ ] No crashes during authentication flow
- [ ] Error messages are clear and helpful

## 📝 Next Steps

After successful testing:
1. **Security**: Implement password hashing
2. **Features**: Add password reset functionality
3. **Admin Panel**: Enhance admin dashboard features
4. **Logging**: Add audit logs for admin actions
5. **Permissions**: Implement role-based access control
6. **Testing**: Write unit tests for authentication
7. **Documentation**: Document admin features for users

## 🚀 Production Deployment

**Before deploying to production:**
1. Change default admin credentials
2. Implement password hashing (BCrypt)
3. Add rate limiting for login attempts
4. Enable ProGuard/R8 for code obfuscation
5. Remove debug logs
6. Test on multiple devices/Android versions
7. Set up crash reporting (Firebase Crashlytics)
8. Configure proper SSL pinning for API calls

---

**Ready to test!** 🎉
