package com.neospark.neohub.controller.admin;

import com.neospark.neohub.dao.OrderDao;
import com.neospark.neohub.dao.OrderDaoImpl;
import com.neospark.neohub.model.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/orders")
public class AdminOrderServlet extends HttpServlet {

    private OrderDao orderDao;

    @Override
    public void init() throws ServletException {
        orderDao = new OrderDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("detail".equals(action)) {
            showOrderDetail(request, response);
        } else {
            showOrderList(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("updateStatus".equals(action)) {
            handleUpdateStatus(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/orders");
        }
    }

    private void showOrderList(HttpServletRequest request,
                                HttpServletResponse response)
            throws ServletException, IOException {

        String statusFilter = request.getParameter("status");
        List<Order> orders;

        if (statusFilter != null && !statusFilter.isEmpty()) {
            orders = orderDao.getOrdersByStatus(statusFilter);
            request.setAttribute("statusFilter", statusFilter);
        } else {
            orders = orderDao.getAllOrders();
        }

        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/WEB-INF/views/admin/orders.jsp")
               .forward(request, response);
    }

    private void showOrderDetail(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        int   orderId = Integer.parseInt(request.getParameter("id"));
        Order order   = orderDao.getOrderById(orderId);

        request.setAttribute("order", order);
        request.getRequestDispatcher("/WEB-INF/views/admin/orderDetail.jsp")
               .forward(request, response);
    }

    private void handleUpdateStatus(HttpServletRequest request,
                                     HttpServletResponse response)
            throws IOException {

        int    orderId   = Integer.parseInt(request.getParameter("orderId"));
        String newStatus = request.getParameter("status");

        // Validate status value
        boolean validStatus = newStatus.equals(Order.STATUS_CONFIRMED)
                           || newStatus.equals(Order.STATUS_PROCESSING)
                           || newStatus.equals(Order.STATUS_SHIPPED)
                           || newStatus.equals(Order.STATUS_DELIVERED)
                           || newStatus.equals(Order.STATUS_CANCELLED);

        if (validStatus) {
            orderDao.updateOrderStatus(orderId, newStatus);
        }

        response.sendRedirect(request.getContextPath()
                + "/admin/orders?action=detail&id=" + orderId);
    }
}