package com.neospark.neohub.controller.user;

import com.neospark.neohub.dao.*;
import com.neospark.neohub.model.Order;
import com.neospark.neohub.model.Payment;
import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.SessionUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

@WebServlet("/user/payment")
public class PaymentServlet extends HttpServlet {

    // Replace with your actual Khalti secret key
    private static final String KHALTI_SECRET_KEY  =
            "live_secret_key_YOUR_KEY_HERE";
    private static final String KHALTI_INITIATE_URL =
            "https://a.khalti.com/api/v2/epayment/initiate/";
    private static final String KHALTI_VERIFY_URL   =
            "https://a.khalti.com/api/v2/epayment/lookup/";

    private OrderDao   orderDao;
    private PaymentDao paymentDao;
    private CartDao    cartDao;

    @Override
    public void init() throws ServletException {
        orderDao   = new OrderDaoImpl();
        paymentDao = new PaymentDaoImpl();
        cartDao    = new CartDaoImpl();
    }

    // Step 1 — Initiate Khalti Payment
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("verify".equals(action)) {
            handleKhaltiCallback(request, response);
            return;
        }

        // Initiate payment
        String idParam = request.getParameter("orderId");
        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/user/orders");
            return;
        }

        User  loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");
        int   orderId      = Integer.parseInt(idParam);
        Order order        = orderDao.getOrderById(orderId);

        if (order == null || order.getUserId() != loggedInUser.getId()) {
            response.sendRedirect(request.getContextPath() + "/user/orders");
            return;
        }

        // Amount in paisa (1 Rs = 100 paisa)
        long amountInPaisa = order.getTotalAmount()
                                   .multiply(java.math.BigDecimal.valueOf(100))
                                   .longValue();

        String returnUrl = request.getScheme() + "://" + request.getServerName()
                         + ":" + request.getServerPort()
                         + request.getContextPath()
                         + "/user/payment?action=verify&orderId=" + orderId;

        String jsonPayload = "{"
                + "\"return_url\":\"" + returnUrl + "\","
                + "\"website_url\":\"" + request.getScheme() + "://"
                + request.getServerName() + ":" + request.getServerPort()
                + request.getContextPath() + "\","
                + "\"amount\":" + amountInPaisa + ","
                + "\"purchase_order_id\":\"ORDER-" + orderId + "\","
                + "\"purchase_order_name\":\"NEO-HUB Order #" + orderId + "\","
                + "\"customer_info\":{"
                + "\"name\":\"" + loggedInUser.getFullName() + "\","
                + "\"email\":\"" + loggedInUser.getEmail() + "\""
                + "}"
                + "}";

        String khaltiResponse = sendKhaltiRequest(KHALTI_INITIATE_URL, jsonPayload);

        // Parse pidx and payment_url from response
        String pidx       = extractJsonValue(khaltiResponse, "pidx");
        String paymentUrl = extractJsonValue(khaltiResponse, "payment_url");

        if (pidx == null || paymentUrl == null) {
            request.setAttribute("error", "Failed to initiate payment. Try again.");
            response.sendRedirect(request.getContextPath()
                    + "/user/orders?action=failure");
            return;
        }

        // Update payment record with pidx
        Payment payment = paymentDao.getPaymentByOrderId(orderId);
        if (payment != null) {
            paymentDao.updatePaymentStatus(payment.getId(),
                    Payment.STATUS_PENDING, pidx);
        }

        // Redirect to Khalti payment page
        response.sendRedirect(paymentUrl);
    }

    // Step 2 — Khalti Callback / Verification
    private void handleKhaltiCallback(HttpServletRequest request,
                                       HttpServletResponse response)
            throws IOException {

        String pidx    = request.getParameter("pidx");
        String status  = request.getParameter("status");
        String orderId = request.getParameter("orderId");

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");

        if (!"Completed".equals(status) || pidx == null) {
            response.sendRedirect(request.getContextPath()
                    + "/user/orders?action=failure");
            return;
        }

        // Verify with Khalti
        String jsonPayload    = "{\"pidx\":\"" + pidx + "\"}";
        String verifyResponse = sendKhaltiRequest(KHALTI_VERIFY_URL, jsonPayload);
        String verifiedStatus = extractJsonValue(verifyResponse, "status");

        if ("Completed".equals(verifiedStatus)) {
            String transactionId = extractJsonValue(verifyResponse, "transaction_id");
            Payment payment = paymentDao.getPaymentByPidx(pidx);

            if (payment != null) {
                paymentDao.updatePaymentStatus(payment.getId(),
                        Payment.STATUS_COMPLETED, transactionId);
                orderDao.updateOrderStatus(Integer.parseInt(orderId),
                        Order.STATUS_CONFIRMED);
            }

            // Clear cart
            cartDao.clearCart(loggedInUser.getId());
            response.sendRedirect(request.getContextPath()
                    + "/user/orderSuccess?orderId=" + orderId);
        } else {
            response.sendRedirect(request.getContextPath()
                    + "/user/orders?action=failure");
        }
    }

    // Helper — send HTTP POST to Khalti API
    private String sendKhaltiRequest(String urlStr, String jsonPayload)
            throws IOException {

        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Key " + KHALTI_SECRET_KEY);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonPayload.getBytes(StandardCharsets.UTF_8));
        }

        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
        }
        return sb.toString();
    }

    // Simple JSON value extractor (avoids needing a JSON library)
    private String extractJsonValue(String json, String key) {
        if (json == null) return null;
        String searchKey = "\"" + key + "\"";
        int idx = json.indexOf(searchKey);
        if (idx == -1) return null;
        int colonIdx = json.indexOf(":", idx);
        if (colonIdx == -1) return null;
        int start = json.indexOf("\"", colonIdx) + 1;
        int end   = json.indexOf("\"", start);
        if (start <= 0 || end <= 0) return null;
        return json.substring(start, end);
    }
}