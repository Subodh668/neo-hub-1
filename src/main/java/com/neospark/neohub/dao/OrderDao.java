package com.neospark.neohub.dao;

import java.util.List;
import java.util.Map;

import com.neospark.neohub.model.Order;
import com.neospark.neohub.model.OrderItem;

public interface OrderDao {
    // Create
    int placeOrder(Order order);
    boolean addOrderItems(int orderId, List<OrderItem> items);

    // Read
    Order getOrderById(int id);
    List<Order> getOrdersByUserId(int userId);
    List<Order> getAllOrders();
    List<Order> getOrdersByStatus(String status);
    List<OrderItem> getOrderItems(int orderId);

    // Update
    boolean updateOrderStatus(int orderId, String status);
    boolean cancelOrder(int orderId);

    // Analytics
    int getTotalOrders();
    double getTotalRevenue();
    List<Map<String, Object>> getRevenueByMonth();
    List<Map<String, Object>> getTopSellingProducts(int limit);
    List<Map<String, Object>> getSalesByCategory();
}