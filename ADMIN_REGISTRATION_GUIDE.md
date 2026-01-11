# Admin Registration & Login - User Guide

## Overview
The Android app now supports dynamic admin registration and database-backed authentication, replacing the previous hardcoded credentials system.

## Features

### 1. Admin Registration
New admins can register themselves through the registration screen with the following features:
- **Username validation**: Minimum 3 characters, must be unique
- **Password validation**: Minimum 6 characters
- **Password confirmation**: Must match the password field
- **Full name**: Required field for admin profile
- **Automatic login**: After successful registration, users are automatically logged in
- **Database storage**: All admin accounts are securely stored in the Room database

### 2. Admin Login
Admins can log in using their registered credentials:
- **Database authentication**: Credentials are verified against the Room database
- **Default admin account**: A default admin is automatically created on first run
- **Error handling**: Clear error messages for invalid credentials
- **Registration link**: Easy access to registration from the login screen

## How to Use

### For First-Time Setup

#### Option 1: Use Default Admin Account
1. Launch the app
2. Navigate to Admin Login
3. Use these credentials:
   - **Username**: `admin`
   - **Password**: `admin123`
4. Click "Login"
5. You'll be redirected to the Admin Dashboard

#### Option 2: Register a New Admin Account
1. Launch the app
2. Navigate to Admin Login
3. Click "Don't have an admin account? Register here"
4. Fill in the registration form:
   - Enter a unique username (min 3 characters)
   - Enter your full name
   - Create a password (min 6 characters)
   - Confirm your password
5. Click "Register Admin"
6. Upon success, you'll be automatically logged in and redirected to the Admin Dashboard

### For Subsequent Logins
1. Launch the app
2. Navigate to Admin Login
3. Enter your registered username and password
4. Click "Login"
5. You'll be redirected to the Admin Dashboard

## Navigation Flow

```
LoginActivity (Main)
    ↓
    ├─> [User Login] → ProfileActivity
    │
    └─> [Admin Login Button] → AdminLoginActivity
                                    ↓
                                    ├─> [Login] → AdminDashboardActivity
                                    │
                                    └─> [Register Link] → AdminRegistrationActivity
                                                              ↓
                                                              [Register] → AdminDashboardActivity
```

## Technical Details

### Database Schema
Admin accounts are stored in the `admins` table with the following structure:
- `adminId` (Primary Key): Unique identifier (e.g., "ADMIN_1234567890")
- `username` (Unique): Admin's username
- `password`: Admin's password (plain text - should be hashed in production)
- `fullName`: Admin's full name
- `createdAt`: Timestamp of account creation
- `isActive`: Boolean flag for account status

### Default Admin
The system automatically creates a default admin account on first database initialization:
```
Username: admin
Password: admin123
Full Name: System Administrator
```

### Validation Rules
**Username:**
- Minimum length: 3 characters
- Must be unique in the database
- Cannot be empty

**Password:**
- Minimum length: 6 characters
- Cannot be empty
- Must match confirmation field during registration

**Full Name:**
- Cannot be empty
- Used for display purposes in the admin dashboard

## Security Considerations

### Current Implementation (Development)
- Passwords are stored as plain text in the Room database
- No encryption is applied to sensitive data
- No session timeout mechanism
- No password reset functionality

### Recommended Production Improvements
1. **Password Hashing**: Implement BCrypt, PBKDF2, or Argon2 for password storage
2. **Encryption**: Use Android Keystore for storing sensitive data
3. **Session Management**: Implement token-based authentication with expiration
4. **Password Reset**: Add email-based password recovery
5. **Two-Factor Authentication**: Consider adding 2FA for enhanced security
6. **Rate Limiting**: Prevent brute-force attacks on login
7. **Audit Logging**: Track admin actions for security monitoring
8. **Role-Based Access Control**: Implement different permission levels (Super Admin, Admin, Moderator)

## Troubleshooting

### "Username already exists" Error
**Cause**: The username you're trying to register is already taken.
**Solution**: Choose a different username or try logging in with existing credentials.

### "Invalid admin credentials" Error
**Cause**: The username or password you entered is incorrect.
**Solution**: 
- Verify you're entering the correct credentials
- Ensure Caps Lock is not enabled
- Try registering a new account if you forgot your credentials

### Cannot Access Admin Dashboard
**Cause**: You may not be logged in or the session expired.
**Solution**: Return to the Admin Login screen and log in again.

### Progress Bar Stuck
**Cause**: Network or database operation is taking too long.
**Solution**:
- Check your internet connection
- Wait a few more seconds
- Restart the app if it persists

## API Reference

### AdminRepository Methods

#### `authenticate(username, password, callback)`
Authenticates an admin user against the database.
- **Parameters**:
  - `username` (String): Admin's username
  - `password` (String): Admin's password
  - `callback` (AuthCallback): Callback for success/error
- **Callback Methods**:
  - `onSuccess(Admin)`: Called when authentication succeeds
  - `onError(String)`: Called when authentication fails

#### `registerAdmin(username, password, fullName, callback)`
Registers a new admin account.
- **Parameters**:
  - `username` (String): Desired username (min 3 chars, must be unique)
  - `password` (String): Desired password (min 6 chars)
  - `fullName` (String): Admin's full name
  - `callback` (AuthCallback): Callback for success/error
- **Callback Methods**:
  - `onSuccess(Admin)`: Called when registration succeeds
  - `onError(String)`: Called when registration fails (e.g., duplicate username)

## Testing Checklist

Before deploying to production, ensure you test:
- ✅ Default admin login works
- ✅ New admin registration with valid data
- ✅ Registration validation (short username, short password, mismatched passwords)
- ✅ Duplicate username detection
- ✅ Login with newly registered account
- ✅ Navigation between login and registration screens
- ✅ UI responsiveness and loading indicators
- ✅ Error message display
- ✅ Database persistence (data survives app restart)
- ✅ Multiple admin accounts can coexist

## Future Enhancements

1. **Admin Management Interface**: View/manage all admin accounts
2. **Password Change**: Allow admins to change their password
3. **Account Deactivation**: Disable admin accounts without deletion
4. **Profile Editing**: Update admin profile information
5. **Admin Roles**: Different permission levels (Super Admin, Regular Admin, Moderator)
6. **Activity Logs**: Track admin actions for auditing
7. **Email Notifications**: Send account creation/login notifications
8. **Password Strength Meter**: Visual indicator for password strength
9. **Remember Me**: Option to stay logged in
10. **Biometric Authentication**: Use fingerprint/face recognition for login

## Support

For issues or questions:
1. Check the troubleshooting section above
2. Review the implementation documentation in `ADMIN_REGISTRATION_IMPLEMENTATION.md`
3. Check the Android Studio logs for detailed error messages
4. Verify database state using Android Studio's Database Inspector

---

**Last Updated**: January 11, 2026
**Version**: 1.0.0

