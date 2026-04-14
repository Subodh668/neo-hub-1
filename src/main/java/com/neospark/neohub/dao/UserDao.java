package com.neospark.neohub.dao;

import java.util.List;

import com.neospark.neohub.model.User;

public interface UserDao {
    // Create
    boolean registerUser(User user);

    // Read
    User findUserById(int id);
    User findUserByEmail(String email);
    List<User> getAllUsers();
    boolean emailExists(String email);

    // Update
    boolean updateProfile(User user);
    boolean updatePassword(int userId, String hashedPassword);
    boolean updateProfileImage(int userId, String imagePath);
    boolean toggleUserStatus(int userId, boolean isActive);

    // Delete
    boolean deleteUser(int userId);

    // Points
    int getUserPoints(int userId);
}