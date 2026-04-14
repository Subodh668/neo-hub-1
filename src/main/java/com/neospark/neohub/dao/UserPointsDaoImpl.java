package com.neospark.neohub.dao;

import com.neospark.neohub.model.UserPoints;
import com.neospark.neohub.utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserPointsDaoImpl implements UserPointsDao {

    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }

    private UserPoints mapResultSet(ResultSet rs) throws SQLException {
        UserPoints up = new UserPoints();
        up.setId(rs.getInt("id"));
        up.setUserId(rs.getInt("user_id"));
        up.setTransactionPoints(rs.getInt("transaction_points"));
        up.setTransactionType(rs.getString("transaction_type"));
        up.setDescription(rs.getString("description"));
        up.setOrderId(rs.getInt("order_id"));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) up.setCreatedAt(createdAt.toLocalDateTime());
        return up;
    }

    @Override
    public boolean addPoints(int userId, int points, String description, int orderId) {
        String sql = "INSERT INTO user_points (user_id, transaction_points, " +
                     "transaction_type, description, order_id) VALUES (?, ?, 'EARNED', ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, points);
            ps.setString(3, description);
            ps.setInt(4, orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean usePoints(int userId, int points, String description, int orderId) {
        if (!hasEnoughPoints(userId, points)) return false;
        String sql = "INSERT INTO user_points (user_id, transaction_points, " +
                     "transaction_type, description, order_id) VALUES (?, ?, 'USED', ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, points);
            ps.setString(3, description);
            ps.setInt(4, orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public int getPointsBalance(int userId) {
        String sql = "SELECT COALESCE(SUM(CASE WHEN transaction_type = 'EARNED' " +
                     "THEN transaction_points ELSE -transaction_points END), 0) " +
                     "FROM user_points WHERE user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<UserPoints> getPointsHistory(int userId) {
        List<UserPoints> list = new ArrayList<>();
        String sql = "SELECT * FROM user_points WHERE user_id = ? ORDER BY created_at DESC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapResultSet(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean hasEnoughPoints(int userId, int requiredPoints) {
        return getPointsBalance(userId) >= requiredPoints;
    }
}