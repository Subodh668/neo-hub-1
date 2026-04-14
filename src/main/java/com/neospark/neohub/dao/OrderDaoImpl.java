package com.neospark.neohub.dao;

import com.neospark.neohub.model.Order;
import com.neospark.neohub.model.OrderItem;
import com.neospark.neohub.utils.DatabaseConnection;

import java.sql.*;
import java.util.*;

public class OrderDaoImpl implements OrderDao {

    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }

    private Order mapOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setId(rs.getInt("id"));
        order.setUserId(rs.getInt("user_id"));
        try { order.setUserFullName(rs.getString("full_name")); } catch (SQLException ignored) {}
        try { order.setUserEmail(rs.getString("email")); }       catch (SQLException ignored) {}
        order.setDeliveryProvince(rs.getString("delivery_province"));
        order.setDeliveryDistrict(rs.getString("delivery_district"));
        order.setDeliveryCity(rs.getString("delivery_city"));
        order.setDeliveryWard(rs.getString("delivery_ward"));
        order.setDeliveryStreet(rs.getString("delivery_street"));
        order.setDeliveryLandmark(rs.getString("delivery_landmark"));
        order.setDeliveryPhone(rs.getString("delivery_phone"));
        order.setSubtotal(rs.getBigDecimal("subtotal"));
        order.setDiscountAmount(rs.getBigDecimal("discount_amount"));
        order.setTotalAmount(rs.getBigDecimal("total_amount"));
        order.setPromoCode(rs.getString("promo_code"));
        order.setPointsUsed(rs.getInt("points_used"));
        order.setPointsEarned(rs.getInt("points_earned"));
        order.setStatus(rs.getString("status"));
        order.setNotes(rs.getString("notes"));
        Timestamp createdAt = rs.getTimestamp("created_at");
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (createdAt != null) order.setCreatedAt(createdAt.toLocalDateTime());
        if (updatedAt != null) order.setUpdatedAt(updatedAt.toLocalDateTime());
        return order;
    }

    private OrderItem mapOrderItem(ResultSet rs) throws SQLException {
        OrderItem item = new OrderItem();
        item.setId(rs.getInt("id"));
        item.setOrderId(rs.getInt("order_id"));
        item.setProductId(rs.getInt("product_id"));
        item.setProductName(rs.getString("product_name"));
        item.setQuantity(rs.getInt("quantity"));
        item.setUnitPrice(rs.getBigDecimal("unit_price"));
        try { item.setProductImage(rs.getString("image")); } catch (SQLException ignored) {}
        return item;
    }

    @Override
    public int placeOrder(Order order) {
        String sql = "INSERT INTO orders (user_id, delivery_province, delivery_district, " +
                     "delivery_city, delivery_ward, delivery_street, delivery_landmark, " +
                     "delivery_phone, subtotal, discount_amount, total_amount, promo_code, " +
                     "points_used, points_earned, status, notes) " +
                     "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,'PENDING',?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getUserId());
            ps.setString(2, order.getDeliveryProvince());
            ps.setString(3, order.getDeliveryDistrict());
            ps.setString(4, order.getDeliveryCity());
            ps.setString(5, order.getDeliveryWard());
            ps.setString(6, order.getDeliveryStreet());
            ps.setString(7, order.getDeliveryLandmark());
            ps.setString(8, order.getDeliveryPhone());
            ps.setBigDecimal(9, order.getSubtotal());
            ps.setBigDecimal(10, order.getDiscountAmount());
            ps.setBigDecimal(11, order.getTotalAmount());
            ps.setString(12, order.getPromoCode());
            ps.setInt(13, order.getPointsUsed());
            ps.setInt(14, order.getPointsEarned());
            ps.setString(15, order.getNotes());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public boolean addOrderItems(int orderId, List<OrderItem> items) {
        String sql = "INSERT INTO order_items (order_id, product_id, product_name, " +
                     "quantity, unit_price) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (OrderItem item : items) {
                ps.setInt(1, orderId);
                ps.setInt(2, item.getProductId());
                ps.setString(3, item.getProductName());
                ps.setInt(4, item.getQuantity());
                ps.setBigDecimal(5, item.getUnitPrice());
                ps.addBatch();
            }
            ps.executeBatch();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Order getOrderById(int id) {
        String sql = "SELECT o.*, u.full_name, u.email FROM orders o " +
                     "JOIN users u ON o.user_id = u.id WHERE o.id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Order order = mapOrder(rs);
                order.setOrderItems(getOrderItems(id));
                return order;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Order> getOrdersByUserId(int userId) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT o.*, u.full_name, u.email FROM orders o " +
                     "JOIN users u ON o.user_id = u.id WHERE o.user_id = ? " +
                     "ORDER BY o.created_at DESC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapOrder(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT o.*, u.full_name, u.email FROM orders o " +
                     "JOIN users u ON o.user_id = u.id ORDER BY o.created_at DESC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapOrder(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Order> getOrdersByStatus(String status) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT o.*, u.full_name, u.email FROM orders o " +
                     "JOIN users u ON o.user_id = u.id WHERE o.status = ? " +
                     "ORDER BY o.created_at DESC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapOrder(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<OrderItem> getOrderItems(int orderId) {
        List<OrderItem> list = new ArrayList<>();
        String sql = "SELECT oi.*, p.image FROM order_items oi " +
                     "LEFT JOIN products p ON oi.product_id = p.id WHERE oi.order_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapOrderItem(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateOrderStatus(int orderId, String status) {
        String sql = "UPDATE orders SET status = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean cancelOrder(int orderId) {
        return updateOrderStatus(orderId, Order.STATUS_CANCELLED);
    }

    @Override
    public int getTotalOrders() {
        String sql = "SELECT COUNT(*) FROM orders";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public double getTotalRevenue() {
        String sql = "SELECT COALESCE(SUM(total_amount), 0) FROM orders " +
                     "WHERE status != 'CANCELLED'";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<Map<String, Object>> getRevenueByMonth() {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT DATE_FORMAT(created_at, '%Y-%m') AS month, " +
                     "SUM(total_amount) AS revenue FROM orders " +
                     "WHERE status != 'CANCELLED' " +
                     "GROUP BY month ORDER BY month DESC LIMIT 12";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("month", rs.getString("month"));
                row.put("revenue", rs.getDouble("revenue"));
                list.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> getTopSellingProducts(int limit) {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT oi.product_name, SUM(oi.quantity) AS total_sold, " +
                     "SUM(oi.quantity * oi.unit_price) AS revenue " +
                     "FROM order_items oi JOIN orders o ON oi.order_id = o.id " +
                     "WHERE o.status != 'CANCELLED' " +
                     "GROUP BY oi.product_id, oi.product_name " +
                     "ORDER BY total_sold DESC LIMIT ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, limit);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("productName", rs.getString("product_name"));
                row.put("totalSold", rs.getInt("total_sold"));
                row.put("revenue", rs.getDouble("revenue"));
                list.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> getSalesByCategory() {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT c.name AS category, SUM(oi.quantity) AS total_sold " +
                     "FROM order_items oi " +
                     "JOIN products p ON oi.product_id = p.id " +
                     "JOIN categories c ON p.category_id = c.id " +
                     "JOIN orders o ON oi.order_id = o.id " +
                     "WHERE o.status != 'CANCELLED' " +
                     "GROUP BY c.id, c.name ORDER BY total_sold DESC";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("category", rs.getString("category"));
                row.put("totalSold", rs.getInt("total_sold"));
                list.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}