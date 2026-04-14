package com.neospark.neohub.dao;

import com.neospark.neohub.model.Payment;
import com.neospark.neohub.utils.DatabaseConnection;

import java.sql.*;

public class PaymentDaoImpl implements PaymentDao {

    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }

    private Payment mapResultSet(ResultSet rs) throws SQLException {
        Payment p = new Payment();
        p.setId(rs.getInt("id"));
        p.setOrderId(rs.getInt("order_id"));
        p.setPaymentMethod(rs.getString("payment_method"));
        p.setTransactionId(rs.getString("transaction_id"));
        p.setPidx(rs.getString("pidx"));
        p.setAmount(rs.getBigDecimal("amount"));
        p.setStatus(rs.getString("status"));
        Timestamp paidAt   = rs.getTimestamp("paid_at");
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (paidAt != null)    p.setPaidAt(paidAt.toLocalDateTime());
        if (createdAt != null) p.setCreatedAt(createdAt.toLocalDateTime());
        return p;
    }

    @Override
    public boolean createPayment(Payment payment) {
        String sql = "INSERT INTO payments (order_id, payment_method, pidx, amount, status) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, payment.getOrderId());
            ps.setString(2, payment.getPaymentMethod());
            ps.setString(3, payment.getPidx());
            ps.setBigDecimal(4, payment.getAmount());
            ps.setString(5, payment.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Payment getPaymentByOrderId(int orderId) {
        String sql = "SELECT * FROM payments WHERE order_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Payment getPaymentByTransactionId(String transactionId) {
        String sql = "SELECT * FROM payments WHERE transaction_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, transactionId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Payment getPaymentByPidx(String pidx) {
        String sql = "SELECT * FROM payments WHERE pidx = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pidx);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean updatePaymentStatus(int paymentId, String status, String transactionId) {
        String sql = "UPDATE payments SET status = ?, transaction_id = ?, " +
                     "paid_at = CASE WHEN ? = 'COMPLETED' THEN NOW() ELSE paid_at END " +
                     "WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, transactionId);
            ps.setString(3, status);
            ps.setInt(4, paymentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}