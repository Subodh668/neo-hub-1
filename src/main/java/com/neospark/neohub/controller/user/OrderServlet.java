package com.neospark.neohub.controller.user;

import com.neospark.neohub.dao.OrderDao;
import com.neospark.neohub.dao.OrderDaoImpl;
import com.neospark.neohub.model.Order;
import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.SessionUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/user/orders")
public class OrderServlet extends HttpServlet {

    private OrderDao orderDao;

    @Override
    public void init() throws ServletException {
        orderDao = new OrderDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");

        if ("detail".equals(action)) {
            showOrderDetail(request, response, loggedInUser);
        } else if ("success".equals(action)) {
            showOrderSuccess(request, response, loggedInUser);
        } else if ("failure".equals(action)) {
            showOrderFailure(request, response);
        } else {
            showOrderHistory(request, response, loggedInUser);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");

        if ("cancel".equals(action)) {
            handleCancelOrder(request, response, loggedInUser);
        }
    }

    private void showOrderHistory(HttpServletRequest request,
                                   HttpServletResponse response, User loggedInUser)
            throws ServletException, IOException {

        List<Order> orders = orderDao.getOrdersByUserId(loggedInUser.getId());
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/WEB-INF/views/user/orderHistory.jsp")
               .forward(request, response);
    }

    private void showOrderDetail(HttpServletRequest request,
                                  HttpServletResponse response, User loggedInUser)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/user/orders");
            return;
        }

        int   orderId = Integer.parseInt(idParam);
        Order order   = orderDao.getOrderById(orderId);

        // Security check — users can only see their own orders
        if (order == null || order.getUserId() != loggedInUser.getId()) {
            response.sendRedirect(request.getContextPath() + "/user/orders");
            return;
        }

        request.setAttribute("order", order);
        request.getRequestDispatcher("/WEB-INF/views/user/orderDetail.jsp")
               .forward(request, response);
    }

    private void showOrderSuccess(HttpServletRequest request,
                                   HttpServletResponse response, User loggedInUser)
            throws ServletException, IOException {

        String idParam = request.getParameter("orderId");
        if (idParam != null) {
            Order order = orderDao.getOrderById(Integer.parseInt(idParam));
            if (order != null && order.getUserId() == loggedInUser.getId()) {
                request.setAttribute("order", order);
            }
        }
        request.getRequestDispatcher("/WEB-INF/views/user/orderSuccess.jsp")
               .forward(request, response);
    }

    private void showOrderFailure(HttpServletRequest request,
                                   HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/user/orderFailure.jsp")
               .forward(request, response);
    }

    private void handleCancelOrder(HttpServletRequest request,
                                    HttpServletResponse response, User loggedInUser)
            throws IOException {

        int   orderId = Integer.parseInt(request.getParameter("orderId"));
        Order order   = orderDao.getOrderById(orderId);

        if (order != null && order.getUserId() == loggedInUser.getId()
                && order.isCancellable()) {
            orderDao.cancelOrder(orderId);
        }
        response.sendRedirect(request.getContextPath() + "/user/orders");
    }
}