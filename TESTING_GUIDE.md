# Testing the New Admin Features

## Quick Test Guide

### Prerequisites
1. Build and run the app on your device/emulator
2. Login as admin (use admin credentials from AdminLoginActivity)

### Test Flow

#### 1. Access Admin Dashboard
```
Login → Admin Login → Enter admin credentials → Admin Dashboard
```

#### 2. Test "Manage Contests" Feature
1. Click **"📋 Manage Contests"** button in Admin Dashboard
2. You should see ManageContestsActivity with:
   - List of all contests (or empty state message)
   - Floating Action Button (+) at bottom right
3. **Test Create**: Click FAB → Navigate to CreateContestActivity → Fill form → Save
4. **Test View**: Click "View" button on any contest → See toast with details
5. **Test Delete**: Click "Delete" button → Confirm in dialog → Contest removed
6. **Test Navigation**: Back button returns to Admin Dashboard

#### 3. Test "KUET Team Leaderboard" Feature
1. Click **"🏆 KUET Team Formation Leaderboard"** button in Admin Dashboard
2. You should see ManageLeaderboardActivity with 3 tabs:

**Tab 1: Contests**
- View list of leaderboard contests
- Click FAB (+) → Opens create dialog
- Fill: Contest ID, Name, Description, Max Problems → Click "Create"
- Click "View" on any contest → See toast with details
- Click "Delete" → Confirm → Contest removed

**Tab 2: Standings**
- Select a contest from dropdown (if contests exist)
- View team standings/entries
- Click FAB (+) → Opens add standing dialog
- Fill: Username, Solve Count, Penalty → Click "Save"
- Click Edit (✏️) on any entry → Opens edit dialog → Update → Save
- Click Delete (🗑️) → Confirm → Entry removed

**Tab 3: Combined Leaderboard**
- View overall rankings across all contests
- Read-only view (no edit/delete)
- Shows rank, username, solve count, penalty

#### 4. Test Contest Creation Flow
1. From Admin Dashboard, click **"➕ Create Contest"**
2. Fill in the form:
   - Contest ID (e.g., CF001)
   - Contest Name
   - Description
   - Date (click to pick)
   - Time (click to pick)
   - Duration (minutes)
   - Max Participants
3. Click "Create Contest"
4. Navigate to "Manage Contests" to verify it was created

### Expected Behaviors

#### ✅ Success Indicators
- No "feature coming soon" toasts
- All buttons navigate to working activities
- Data loads in RecyclerViews
- Dialogs open for create/edit operations
- Delete confirmations appear before deletion
- Progress bars show during data loading
- Empty state messages when no data exists

#### ❌ Error Scenarios
- Network errors → Toast message
- Invalid input → Validation error toast
- Empty required fields → "Please fill all fields" toast
- Database errors → "Error loading data" toast

### Navigation Map
```
AdminDashboard
├── View Profile → ProfileActivity (existing)
├── Rating Predictor → RatingPredictorActivity (existing)
├── Create Contest → CreateContestActivity ✨ NEW
├── Manage Contests → ManageContestsActivity ✨ NEW
│   └── FAB → CreateContestActivity
├── Manage Leaderboard → ManageLeaderboardActivity ✨ NEW
│   ├── Tab 0: Contests (FAB → Create Dialog)
│   ├── Tab 1: Standings (FAB → Add Dialog)
│   └── Tab 2: Combined Leaderboard
├── User Management → Toast (not implemented yet)
└── Logout → AdminLoginActivity
```

## Troubleshooting

### Issue: "Feature coming soon" toast still appears
**Solution**: Clean and rebuild the project
```bash
./gradlew clean assembleDebug
```

### Issue: Activities not found
**Solution**: Verify AndroidManifest.xml has:
- ManageContestsActivity
- ManageLeaderboardActivity

### Issue: Layout not found errors
**Solution**: Check these files exist in `app/src/main/res/layout/`:
- activity_manage_contests.xml
- activity_manage_leaderboard.xml
- dialog_create_leaderboard_contest.xml
- dialog_add_standing.xml
- item_leaderboard_contest.xml (updated)
- item_leaderboard_entry.xml (updated)

### Issue: RecyclerView is empty
**Solution**: 
1. Check database has data (create some test contests/entries)
2. Verify repositories are loading data correctly
3. Check logcat for any database errors

## Database State

### Initial State
- Contests table: May be empty (use CreateContestActivity to add)
- Leaderboard_contests table: Empty (use ManageLeaderboardActivity Tab 0 to add)
- Leaderboard_entries table: Empty (use ManageLeaderboardActivity Tab 1 to add)

### Sample Test Data
Create some test data to see the UI in action:
1. Create 2-3 contests via CreateContestActivity
2. Create 1-2 leaderboard contests via ManageLeaderboardActivity Tab 0
3. Add 5-10 standings via ManageLeaderboardActivity Tab 1

## Notes

- All operations are performed on background threads (ExecutorService)
- UI updates use Handler to ensure main thread execution
- Dialogs use Material Design components for consistent styling
- All delete operations require confirmation
- Navigation follows Android back stack conventions

Happy testing! 🎉
