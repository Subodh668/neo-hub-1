<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Dashboard — NEO-HUB Admin</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body class="admin-body">

<%@ include file="adminSidebar.jsp" %>

<div class="admin-main">
  <div class="admin-topbar">
    <h2><i class="fas fa-tachometer-alt"></i> Dashboard</h2>
    <div class="topbar-right">
      <span><i class="fas fa-user"></i>
        ${sessionScope.loggedInUser.fullName}
      </span>
      <a href="${pageContext.request.contextPath}/logout"
         class="btn btn-danger btn-sm">
        <i class="fas fa-sign-out-alt"></i> Logout
      </a>
    </div>
  </div>

  <div class="admin-content">

    <!-- Stats Cards -->
    <div class="stats-grid">
      <div class="stat-card stat-blue">
        <div class="stat-icon"><i class="fas fa-users"></i></div>
        <div class="stat-info">
          <h3>${totalUsers}</h3>
          <p>Total Users</p>
        </div>
      </div>
      <div class="stat-card stat-green">
        <div class="stat-icon"><i class="fas fa-shopping-bag"></i></div>
        <div class="stat-info">
          <h3>${totalOrders}</h3>
          <p>Total Orders</p>
        </div>
      </div>
      <div class="stat-card stat-purple">
        <div class="stat-icon"><i class="fas fa-rupee-sign"></i></div>
        <div class="stat-info">
          <h3>Rs. <fmt:formatNumber value="${totalRevenue}"
                 pattern="#,##0"/></h3>
          <p>Total Revenue</p>
        </div>
      </div>
      <div class="stat-card stat-orange">
        <div class="stat-icon"><i class="fas fa-box"></i></div>
        <div class="stat-info">
          <h3>${totalProducts}</h3>
          <p>Total Products</p>
        </div>
      </div>
    </div>

    <!-- Charts Row -->
    <div class="charts-grid">
      <!-- Revenue Line Chart -->
      <div class="chart-card">
        <h3>Revenue Over Time</h3>
        <canvas id="revenueChart"></canvas>
      </div>

      <!-- Sales by Category Pie Chart -->
      <div class="chart-card">
        <h3>Sales by Category</h3>
        <canvas id="categoryChart"></canvas>
      </div>
    </div>

    <!-- Top Selling Products Bar Chart -->
    <div class="chart-card full-width">
      <h3>Top Selling Products</h3>
      <canvas id="productsChart" height="80"></canvas>
    </div>

    <!-- Low Stock Alert -->
    <c:if test="${not empty lowStockProducts}">
      <div class="alert-card">
        <h3><i class="fas fa-exclamation-triangle"></i> Low Stock Alert</h3>
        <div class="low-stock-grid">
          <c:forEach var="p" items="${lowStockProducts}">
            <div class="low-stock-item">
              <span>${p.name}</span>
              <span class="badge badge-danger">${p.stock} left</span>
            </div>
          </c:forEach>
        </div>
      </div>
    </c:if>

    <!-- Recent Orders -->
    <div class="table-card">
      <div class="table-header">
        <h3>Recent Orders</h3>
        <a href="${pageContext.request.contextPath}/admin/orders"
           class="btn btn-outline btn-sm">View All</a>
      </div>
      <table class="admin-table">
        <thead>
          <tr>
            <th>Order ID</th>
            <th>Customer</th>
            <th>Amount</th>
            <th>Status</th>
            <th>Date</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="order" items="${recentOrders}">
            <tr>
              <td>#${order.id}</td>
              <td>${order.userFullName}</td>
              <td>Rs. <fmt:formatNumber value="${order.totalAmount}"
                         pattern="#,##0.00"/></td>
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
                  <i class="fas fa-eye"></i>
                </a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>

  </div>
</div>

<script>
// Revenue Line Chart
const revenueData = [
  <c:forEach var="r" items="${revenueByMonth}" varStatus="s">
    {month:'${r.month}', revenue:${r.revenue}}<c:if test="${!s.last}">,</c:if>
  </c:forEach>
].reverse();

new Chart(document.getElementById('revenueChart'), {
  type: 'line',
  data: {
    labels: revenueData.map(d => d.month),
    datasets: [{
      label: 'Revenue (Rs.)',
      data: revenueData.map(d => d.revenue),
      borderColor: '#4F46E5',
      backgroundColor: 'rgba(79,70,229,0.1)',
      tension: 0.4,
      fill: true
    }]
  },
  options: { responsive: true, plugins: { legend: { display: false } } }
});

// Category Pie Chart
const catData = [
  <c:forEach var="c" items="${salesByCategory}" varStatus="s">
    {label:'${c.category}', value:${c.totalSold}}<c:if test="${!s.last}">,</c:if>
  </c:forEach>
];

new Chart(document.getElementById('categoryChart'), {
  type: 'doughnut',
  data: {
    labels: catData.map(d => d.label),
    datasets: [{
      data: catData.map(d => d.value),
      backgroundColor: ['#4F46E5','#10B981','#F59E0B',
                        '#EF4444','#8B5CF6','#EC4899','#14B8A6','#F97316']
    }]
  },
  options: { responsive: true }
});

// Top Products Bar Chart
const prodData = [
  <c:forEach var="p" items="${topSellingProducts}" varStatus="s">
    {name:'${p.productName}', sold:${p.totalSold}}<c:if test="${!s.last}">,</c:if>
  </c:forEach>
];

new Chart(document.getElementById('productsChart'), {
  type: 'bar',
  data: {
    labels: prodData.map(d => d.name),
    datasets: [{
      label: 'Units Sold',
      data: prodData.map(d => d.sold),
      backgroundColor: '#4F46E5'
    }]
  },
  options: {
    responsive: true,
    plugins: { legend: { display: false } },
    scales: { y: { beginAtZero: true } }
  }
});
</script>

</body>
</html>