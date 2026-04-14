package com.neospark.neohub.controller.user;

import com.neospark.neohub.dao.*;
import com.neospark.neohub.model.*;
import com.neospark.neohub.utils.SessionUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/user/checkout")
public class CheckoutServlet extends HttpServlet {

    private CartDao       cartDao;
    private OrderDao      orderDao;
    private ProductDao    productDao;
    private PaymentDao    paymentDao;
    private PromoCodeDao  promoCodeDao;
    private UserPointsDao userPointsDao;

    @Override
    public void init() throws ServletException {
        cartDao       = new CartDaoImpl();
        orderDao      = new OrderDaoImpl();
        productDao    = new ProductDaoImpl();
        paymentDao    = new PaymentDaoImpl();
        promoCodeDao  = new PromoCodeDaoImpl();
        userPointsDao = new UserPointsDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");
        Cart cart = cartDao.getCartByUserId(loggedInUser.getId());

        if (cart == null || cart.getItems() == null || cart.getItems().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/user/cart");
            return;
        }

        int pointsBalance = userPointsDao.getPointsBalance(loggedInUser.getId());

        request.setAttribute("cart",          cart);
        request.setAttribute("user",          loggedInUser);
        request.setAttribute("pointsBalance", pointsBalance);
        request.getRequestDispatcher("/WEB-INF/views/user/checkout.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("applyPromo".equals(action)) {
            handleApplyPromo(request, response);
        } else if ("placeOrder".equals(action)) {
            handlePlaceOrder(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/user/checkout");
        }
    }

    private void handleApplyPromo(HttpServletRequest request,
                                   HttpServletResponse response)
            throws ServletException, IOException {

        String    code      = request.getParameter("promoCode");
        PromoCode promoCode = promoCodeDao.getPromoCodeByCode(code);

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");
        Cart cart         = cartDao.getCartByUserId(loggedInUser.getId());

        if (promoCode == null || !promoCode.isValid()) {
            request.setAttribute("promoError", "Invalid or expired promo code");
        } else {
            BigDecimal discount = promoCode.calculateDiscount(cart.getTotalPrice());
            request.setAttribute("promoCode",    promoCode);
            request.setAttribute("promoDiscount", discount);
            request.setAttribute("promoSuccess", "Promo code applied! You save Rs. " + discount);
        }

        int pointsBalance = userPointsDao.getPointsBalance(loggedInUser.getId());
        request.setAttribute("cart",          cart);
        request.setAttribute("user",          loggedInUser);
        request.setAttribute("pointsBalance", pointsBalance);
        request.getRequestDispatcher("/WEB-INF/views/user/checkout.jsp")
               .forward(request, response);
    }

    private void handlePlaceOrder(HttpServletRequest request,
                                   HttpServletResponse response)
            throws ServletException, IOException {

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");
        Cart cart         = cartDao.getCartByUserId(loggedInUser.getId());

        if (cart == null || cart.getItems() == null || cart.getItems().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/user/cart");
            return;
        }

        // Delivery details
        String deliveryProvince = request.getParameter("province");
        String deliveryDistrict = request.getParameter("district");
        String deliveryCity     = request.getParameter("city");
        String deliveryWard     = request.getParameter("ward");
        String deliveryStreet   = request.getParameter("street");
        String deliveryLandmark = request.getParameter("landmark");
        String deliveryPhone    = request.getParameter("phone");
        String paymentMethod    = request.getParameter("paymentMethod");
        String promoCodeStr     = request.getParameter("promoCode");
        String usePointsStr     = request.getParameter("usePoints");
        String notes            = request.getParameter("notes");

        // Calculate amounts
        BigDecimal subtotal       = cart.getTotalPrice();
        BigDecimal discountAmount = BigDecimal.ZERO;
        int        pointsUsed     = 0;

        // Apply promo code
        PromoCode promoCode = null;
        if (promoCodeStr != null && !promoCodeStr.trim().isEmpty()) {
            promoCode = promoCodeDao.getPromoCodeByCode(promoCodeStr.trim());
            if (promoCode != null && promoCode.isValid()) {
                discountAmount = promoCode.calculateDiscount(subtotal);
            }
        }

        // Apply reward points (1 point = Rs. 1)
        if ("true".equals(usePointsStr)) {
            int availablePoints = userPointsDao.getPointsBalance(loggedInUser.getId());
            BigDecimal maxPointsDiscount = subtotal.subtract(discountAmount);
            pointsUsed = Math.min(availablePoints,
                         maxPointsDiscount.intValue());
            discountAmount = discountAmount.add(BigDecimal.valueOf(pointsUsed));
        }

        BigDecimal totalAmount = subtotal.subtract(discountAmount);
        if (totalAmount.compareTo(BigDecimal.ZERO) < 0) totalAmount = BigDecimal.ZERO;

        // Points to earn (1% of total = points)
        int pointsEarned = totalAmount.intValue() / 100;

        // Build Order object
        Order order = new Order();
        order.setUserId(loggedInUser.getId());
        order.setDeliveryProvince(deliveryProvince);
        order.setDeliveryDistrict(deliveryDistrict);
        order.setDeliveryCity(deliveryCity);
        order.setDeliveryWard(deliveryWard);
        order.setDeliveryStreet(deliveryStreet);
        order.setDeliveryLandmark(deliveryLandmark);
        order.setDeliveryPhone(deliveryPhone);
        order.setSubtotal(subtotal);
        order.setDiscountAmount(discountAmount);
        order.setTotalAmount(totalAmount);
        order.setPromoCode(promoCodeStr);
        order.setPointsUsed(pointsUsed);
        order.setPointsEarned(pointsEarned);
        order.setNotes(notes);

        // Build OrderItems from cart
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            OrderItem oi = new OrderItem();
            oi.setProductId(cartItem.getProductId());
            oi.setProductName(cartItem.getProductName());
            oi.setQuantity(cartItem.getQuantity());
            oi.setUnitPrice(cartItem.getUnitPrice());
            orderItems.add(oi);
        }

        // Place order in DB
        int orderId = orderDao.placeOrder(order);
        if (orderId == -1) {
            request.setAttribute("error", "Failed to place order. Please try again.");
            doGet(request, response);
            return;
        }

        // Save order items
        orderDao.addOrderItems(orderId, orderItems);

        // Reduce stock for each product
        for (CartItem item : cart.getItems()) {
            productDao.updateStock(item.getProductId(), item.getQuantity());
        }

        // Handle reward points
        if (pointsUsed > 0) {
            userPointsDao.usePoints(loggedInUser.getId(), pointsUsed,
                    "Used for Order #" + orderId, orderId);
        }
        if (pointsEarned > 0) {
            userPointsDao.addPoints(loggedInUser.getId(), pointsEarned,
                    "Earned from Order #" + orderId, orderId);
        }

        // Increment promo code usage
        if (promoCode != null) {
            promoCodeDao.incrementUsageCount(promoCode.getCode());
        }

        // Create Payment record
        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(totalAmount);
        payment.setStatus(Payment.STATUS_PENDING);

        if (Payment.METHOD_KHALTI.equals(paymentMethod)) {
            payment.setPaymentMethod(Payment.METHOD_KHALTI);
            paymentDao.createPayment(payment);
            // Redirect to Khalti payment
            response.sendRedirect(request.getContextPath()
                    + "/user/payment?orderId=" + orderId);
        } else {
            // Cash on Delivery
            payment.setPaymentMethod(Payment.METHOD_COD);
            paymentDao.createPayment(payment);
            // Clear cart
            cartDao.clearCart(loggedInUser.getId());
            response.sendRedirect(request.getContextPath()
                    + "/user/orderSuccess?orderId=" + orderId);
        }
    }
}