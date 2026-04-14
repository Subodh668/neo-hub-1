package com.neospark.neohub.dao;

import java.util.List;

import com.neospark.neohub.model.UserPoints;

public interface UserPointsDao {
    boolean addPoints(int userId, int points, String description, int orderId);
    boolean usePoints(int userId, int points, String description, int orderId);
    int getPointsBalance(int userId);
    List<UserPoints> getPointsHistory(int userId);
    boolean hasEnoughPoints(int userId, int requiredPoints);
}