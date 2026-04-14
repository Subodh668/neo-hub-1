package com.neospark.neohub.dao;

import com.neospark.neohub.model.PromoCode;
import com.neospark.neohub.utils.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PromoCodeDaoImpl implements PromoCodeDao {

    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }

    private PromoCode mapResultSet(ResultSet rs) throws SQLException {
        PromoCode p = new PromoCode();
        p.setId(rs.getInt("id"));
        p.setCode(rs.getString("code"));
        p.setDescription(rs.getString("description"));
        p.setDiscountPercent(rs.getBigDecimal("discount_percent"));
        p.setMaxDiscountAmount(rs.getBigDecimal("max_discount_amount"));
        p.setMinOrderAmount(rs.getBigDecimal("min_order_amount"));
        p.setUsageLimit(rs.getInt("usage_limit"));
        p.setUsedCount(rs.getInt("used_count"));
        Date expiryDate = rs.getDate("expiry_date");
        if (expiryDate != null) p.setExpiryDate(expiryDate.toLocalDate());
        p.setActive(rs.getBoolean("is_active"));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) p.setCreatedAt(createdAt.toLocalDateTime());
        return p;
    }

    @Override
    public boolean addPromoCode(PromoCode promoCode) {
        String sql = "INSERT INTO promo_codes (code, description, discount_percent, " +
                     "max_discount_amount, min_order_amount, usage_limit, expiry_date) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, promoCode.getCode().toUpperCase());
            ps.setString(2, promoCode.getDescription());
            ps.setBigDecimal(3, promoCode.getDiscountPercent());
            ps.setBigDecimal(4, promoCode.getMaxDiscountAmount());
            ps.setBigDecimal(5, promoCode.getMinOrderAmount());
            ps.setInt(6, promoCode.getUsageLimit());
            ps.setDate(7, promoCode.getExpiryDate() != null
                    ? Date.valueOf(promoCode.getExpiryDate()) : null);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public PromoCode getPromoCodeById(int id) {
        String sql = "SELECT * FROM promo_codes WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public PromoCode getPromoCodeByCode(String code) {
        String sql = "SELECT * FROM promo_codes WHERE code = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code.toUpperCase());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<PromoCode> getAllPromoCodes() {
        List<PromoCode> list = new ArrayList<>();
        String sql = "SELECT * FROM promo_codes ORDER BY created_at DESC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapResultSet(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updatePromoCode(PromoCode promoCode) {
        String sql = "UPDATE promo_codes SET code=?, description=?, discount_percent=?, " +
                     "max_discount_amount=?, min_order_amount=?, usage_limit=?, expiry_date=? " +
                     "WHERE id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, promoCode.getCode().toUpperCase());
            ps.setString(2, promoCode.getDescription());
            ps.setBigDecimal(3, promoCode.getDiscountPercent());
            ps.setBigDecimal(4, promoCode.getMaxDiscountAmount());
            ps.setBigDecimal(5, promoCode.getMinOrderAmount());
            ps.setInt(6, promoCode.getUsageLimit());
            ps.setDate(7, promoCode.getExpiryDate() != null
                    ? Date.valueOf(promoCode.getExpiryDate()) : null);
            ps.setInt(8, promoCode.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deletePromoCode(int id) {
        String sql = "DELETE FROM promo_codes WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean toggleStatus(int id, boolean isActive) {
        String sql = "UPDATE promo_codes SET is_active = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, isActive);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean incrementUsageCount(String code) {
        String sql = "UPDATE promo_codes SET used_count = used_count + 1 WHERE code = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code.toUpperCase());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}