<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Orders — NEO-HUB Admin</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body class="admin-body">
<%@ include file="adminSidebar.jsp" %>

<div class="admin-main">
  <div class="admin-topbar">
    <h2><i class="fas fa-shopping-bag"></i> Orders</h2>
  </div>

  <div class="admin-content">

    <!-- Status Filter Tabs -->
    <div class="filter-tabs">
      <a href="${pageContext.request.contextPath}/admin/orders"
         class="tab ${empty statusFilter ? 'active' : ''}">All</a>
      <a href="${pageContext.request.contextPath}/admin/orders?status=PENDING"
         class="tab ${statusFilter == 'PENDING' ? 'active' : ''}">Pending</a>
      <a href="${pageContext.request.contextPath}/admin/orders?status=CONFIRMED"
         class="tab ${statusFilter == 'CONFIRMED' ? 'active' : ''}">Confirmed</a>
      <a href="${pageContext.request.contextPath}/admin/orders?status=PROCESSING"
         class="tab ${statusFilter == 'PROCESSING' ? 'active' : ''}">Processing</a>
      <a href="${pageContext.request.contextPath}/admin/orders?status=SHIPPED"
         class="tab ${statusFilter == 'SHIPPED' ? 'active' : ''}">Shipped</a>
      <a href="${pageContext.request.contextPath}/admin/orders?status=DELIVERED"
         class="tab ${statusFilter == 'DELIVERED' ? 'active' : ''}">Delivered</a>
      <a href="${pageContext.request.contextPath}/admin/orders?status=CANCELLED"
         class="tab ${statusFilter == 'CANCELLED' ? 'active' : ''}">Cancelled</a>
    </div>

    <div class="table-card">
      <table class="admin-table">
        <thead>
          <tr>
            <th>Order ID</th>
            <th>Customer</th>
            <th>Items</th>
            <th>Total</th>
            <th>Payment</th>
            <th>Status</th>
            <th>Date</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty orders}">
              <tr>
                <td colspan="8" class="text-center">No orders found</td>
              </tr>
            </c:when>
            <c:otherwise>
              <c:forEach var="order" items="${orders}">
                <tr>
                  <td><strong>#${order.id}</strong></td>
                  <td>
                    ${order.userFullName}<br/>
                    <small>${order.userEmail}</small>
                  </td>
                  <td>${order.orderItems.size()} items</td>
                  <td>Rs. <fmt:formatNumber value="${order.totalAmount}"
                             pattern="#,##0.00"/></td>
                  <td>
                    <span class="badge ${order.payment.paymentMethod == 'KHALTI' ? 'badge-purple' : 'badge-info'}">
                      ${order.payment.paymentMethod == 'KHALTI' ? 'Khalti' : 'COD'}
                    </span>
                  </td>
                  <td>
                    <span class="status-badge status-${order.status.toLowerCase()}">
                      ${order.status}
                    </span>
                  </td>
                  <td>
                    <fmt:formatDate value="${order.createdAt}"
                                    pattern="dd MMM yyyy"/>
                  </td>
                  <td>
                    <a href="${pageContext.request.contextPath}/admin/orders?action=detail&id=${order.id}"
                       class="btn btn-outline btn-sm">
                      <i class="fas fa-eye"></i> View
                    </a>
                  </td>
                </tr>
              </c:forEach>
            </c:otherwise>
          </c:choose>
        </tbody>
      </table>
    </div>
  </div>
</div>
</body>
</html>