<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Order #${order.id} — NEO-HUB Admin</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body class="admin-body">
<%@ include file="adminSidebar.jsp" %>

<div class="admin-main">
  <div class="admin-topbar">
    <h2><i class="fas fa-receipt"></i> Order #${order.id}</h2>
    <a href="${pageContext.request.contextPath}/admin/orders"
       class="btn btn-outline">
      <i class="fas fa-arrow-left"></i> Back to Orders
    </a>
  </div>

  <div class="admin-content">
    <div class="order-detail-grid">

      <!-- Order Info -->
      <div class="detail-card">
        <h3>Order Information</h3>
        <div class="detail-row">
          <span>Order ID</span><strong>#${order.id}</strong>
        </div>
        <div class="detail-row">
          <span>Date</span>
          <strong>
            <fmt:formatDate value="${order.createdAt}"
                            pattern="dd MMM yyyy, hh:mm a"/>
          </strong>
        </div>
        <div class="detail-row">
          <span>Status</span>
          <span class="status-badge status-${order.status.toLowerCase()}">
            ${order.status}
          </span>
        </div>
        <div class="detail-row">
          <span>Payment</span>
          <strong>
            ${order.payment.paymentMethod == 'KHALTI' ? 'Khalti' : 'Cash on Delivery'}
          </strong>
        </div>

        <!-- Update Status Form -->
        <div class="mt-3">
          <h4>Update Status</h4>
          <form action="${pageContext.request.contextPath}/admin/orders"
                method="post" class="status-update-form">
            <input type="hidden" name="action"  value="updateStatus"/>
            <input type="hidden" name="orderId" value="${order.id}"/>
            <select name="status">
              <option value="CONFIRMED"
                ${order.status == 'CONFIRMED' ? 'selected' : ''}>
                Confirmed
              </option>
              <option value="PROCESSING"
                ${order.status == 'PROCESSING' ? 'selected' : ''}>
                Processing
              </option>
              <option value="SHIPPED"
                ${order.status == 'SHIPPED' ? 'selected' : ''}>
                Shipped
              </option>
              <option value="DELIVERED"
                ${order.status == 'DELIVERED' ? 'selected' : ''}>
                Delivered
              </option>
              <option value="CANCELLED"
                ${order.status == 'CANCELLED' ? 'selected' : ''}>
                Cancelled
              </option>
            </select>
            <button type="submit" class="btn btn-primary btn-sm">
              <i class="fas fa-save"></i> Update
            </button>
          </form>
        </div>
      </div>

      <!-- Customer Info -->
      <div class="detail-card">
        <h3>Customer Details</h3>
        <div class="detail-row">
          <span>Name</span><strong>${order.userFullName}</strong>
        </div>
        <div class="detail-row">
          <span>Email</span><strong>${order.userEmail}</strong>
        </div>
        <div class="detail-row">
          <span>Phone</span><strong>${order.deliveryPhone}</strong>
        </div>
        <h4 class="mt-2">Delivery Address</h4>
        <p>${order.deliveryFullAddress}</p>
        <c:if test="${not empty order.notes}">
          <h4 class="mt-2">Order Notes</h4>
          <p>${order.notes}</p>
        </c:if>
      </div>

    </div>

    <!-- Order Items -->
    <div class="table-card mt-3">
      <h3>Order Items</h3>
      <table class="admin-table">
        <thead>
          <tr>
            <th>Product</th>
            <th>Unit Price</th>
            <th>Quantity</th>
            <th>Subtotal</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="item" items="${order.orderItems}">
            <tr>
              <td>
                <div class="cart-product">
                  <c:if test="${not empty item.productImage}">
                    <img src="${pageContext.request.contextPath}/static/uploads/products/${item.productImage}"
                         class="table-img" alt="${item.productName}"/>
                  </c:if>
                  ${item.productName}
                </div>
              </td>
              <td>Rs. <fmt:formatNumber value="${item.unitPrice}"
                         pattern="#,##0.00"/></td>
              <td>${item.quantity}</td>
              <td>Rs. <fmt:formatNumber value="${item.subtotal}"
                         pattern="#,##0.00"/></td>
            </tr>
          </c:forEach>
        </tbody>
      </table>

      <!-- Totals -->
      <div class="order-totals">
        <div class="total-row">
          <span>Subtotal</span>
          <span>Rs. <fmt:formatNumber value="${order.subtotal}"
                     pattern="#,##0.00"/></span>
        </div>
        <c:if test="${order.discountAmount > 0}">
          <div class="total-row text-success">
            <span>Discount</span>
            <span>− Rs. <fmt:formatNumber value="${order.discountAmount}"
                         pattern="#,##0.00"/></span>
          </div>
        </c:if>
        <div class="total-row total-final">
          <strong>Total</strong>
          <strong>Rs. <fmt:formatNumber value="${order.totalAmount}"
                       pattern="#,##0.00"/></strong>
        </div>
      </div>
    </div>

  </div>
</div>
</body>
</html>