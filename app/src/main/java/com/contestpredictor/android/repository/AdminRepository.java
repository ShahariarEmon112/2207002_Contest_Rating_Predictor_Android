package com.contestpredictor.android.repository;

import android.content.Context;
import com.contestpredictor.android.database.*;
import com.contestpredictor.android.model.Admin;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Repository for Admin operations
 */
public class AdminRepository {
    private static AdminRepository instance;
    private AdminDao adminDao;
    private ExecutorService executor;
    private Admin currentAdmin;

    private AdminRepository(Context context) {
        AppDatabase database = AppDatabase.getInstance(context);
        adminDao = database.adminDao();
        executor = Executors.newSingleThreadExecutor();
        initializeDefaultAdmin();
    }

    public static synchronized AdminRepository getInstance(Context context) {
        if (instance == null) {
            instance = new AdminRepository(context.getApplicationContext());
        }
        return instance;
    }

    private void initializeDefaultAdmin() {
        executor.execute(() -> {
            if (adminDao.getAdminCount() == 0) {
                // Create default admin
                AdminEntity admin = new AdminEntity(
                    "ADMIN_DEFAULT",
                    "admin",
                    "admin123",
                    "System Administrator",
                    System.currentTimeMillis(),
                    true
                );
                adminDao.insert(admin);
            }
        });
    }

    public void authenticate(String username, String password, AuthCallback callback) {
        executor.execute(() -> {
            AdminEntity adminEntity = adminDao.authenticate(username, password);
            if (adminEntity != null) {
                currentAdmin = entityToModel(adminEntity);
                callback.onSuccess(currentAdmin);
            } else {
                callback.onError("Invalid admin credentials");
            }
        });
    }

    public Admin getCurrentAdmin() {
        return currentAdmin;
    }

    public void setCurrentAdmin(Admin admin) {
        this.currentAdmin = admin;
    }

    public void logout() {
        currentAdmin = null;
    }

    public void getAllAdmins(AdminsCallback callback) {
        executor.execute(() -> {
            List<AdminEntity> entities = adminDao.getAllAdmins();
            List<Admin> admins = new ArrayList<>();
            for (AdminEntity entity : entities) {
                admins.add(entityToModel(entity));
            }
            callback.onSuccess(admins);
        });
    }

    public void registerAdmin(String username, String password, String fullName, AuthCallback callback) {
        executor.execute(() -> {
            // Check if username already exists
            AdminEntity existingAdmin = adminDao.getAdminByUsername(username);
            if (existingAdmin != null) {
                callback.onError("Username already exists");
                return;
            }

            // Create new admin
            AdminEntity newAdmin = new AdminEntity(
                "ADMIN_" + System.currentTimeMillis(),
                username,
                password,
                fullName,
                System.currentTimeMillis(),
                true
            );

            adminDao.insert(newAdmin);
            currentAdmin = entityToModel(newAdmin);
            callback.onSuccess(currentAdmin);
        });
    }

    private Admin entityToModel(AdminEntity entity) {
        Admin admin = new Admin(
            entity.getAdminId(),
            entity.getUsername(),
            entity.getPassword(),
            entity.getFullName()
        );
        admin.setCreatedAt(entity.getCreatedAt());
        admin.setActive(entity.isActive());
        return admin;
    }

    private AdminEntity modelToEntity(Admin admin) {
        return new AdminEntity(
            admin.getAdminId(),
            admin.getUsername(),
            admin.getPassword(),
            admin.getFullName(),
            admin.getCreatedAt(),
            admin.isActive()
        );
    }

    // Callbacks
    public interface AuthCallback {
        void onSuccess(Admin admin);
        void onError(String message);
    }

    public interface AdminsCallback {
        void onSuccess(List<Admin> admins);
    }
}
