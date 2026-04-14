package com.neospark.neohub.controller.admin;

import com.neospark.neohub.dao.*;
import com.neospark.neohub.model.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private UserDao    userDao;
    private OrderDao   orderDao;
    private ProductDao productDao;

    @Override
    public void init() throws ServletException {
        userDao    = new UserDaoImpl();
        orderDao   = new OrderDaoImpl();
        productDao = new ProductDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Summary stats
        int    totalUsers    = userDao.getAllUsers().size();
        int    totalOrders   = orderDao.getTotalOrders();
        double totalRevenue  = orderDao.getTotalRevenue();
        int    totalProducts = productDao.getTotalProducts();

        // Recent orders
        List<Order> recentOrders = orderDao.getAllOrders();
        if (recentOrders.size() > 10)
            recentOrders = recentOrders.subList(0, 10);

        // Pending orders count
        long pendingOrders = orderDao.getOrdersByStatus(Order.STATUS_PENDING).size();

        // Chart data
        List<Map<String, Object>> revenueByMonth      = orderDao.getRevenueByMonth();
        List<Map<String, Object>> topSellingProducts   = orderDao.getTopSellingProducts(5);
        List<Map<String, Object>> salesByCategory      = orderDao.getSalesByCategory();

        // Low stock alert
        List<com.neospark.neohub.model.Product> lowStockProducts =
                productDao.getLowStockProducts(5);

        request.setAttribute("totalUsers",         totalUsers);
        request.setAttribute("totalOrders",        totalOrders);
        request.setAttribute("totalRevenue",       totalRevenue);
        request.setAttribute("totalProducts",      totalProducts);
        request.setAttribute("pendingOrders",      pendingOrders);
        request.setAttribute("recentOrders",       recentOrders);
        request.setAttribute("revenueByMonth",     revenueByMonth);
        request.setAttribute("topSellingProducts", topSellingProducts);
        request.setAttribute("salesByCategory",    salesByCategory);
        request.setAttribute("lowStockProducts",   lowStockProducts);

        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp")
                .forward(request, response);
    }
}