<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<aside class="admin-sidebar">
  <div class="sidebar-logo">
    <i class="fas fa-microchip"></i>
    <span>NEO-HUB</span>
    <small>Admin Panel</small>
  </div>

  <nav class="sidebar-nav">
    <a href="${pageContext.request.contextPath}/admin/dashboard"
       class="nav-item ${pageContext.request.servletPath.contains('dashboard') ? 'active' : ''}">
      <i class="fas fa-tachometer-alt"></i> Dashboard
    </a>
    <a href="${pageContext.request.contextPath}/admin/products"
       class="nav-item ${pageContext.request.servletPath.contains('product') ? 'active' : ''}">
      <i class="fas fa-box"></i> Products
    </a>
    <a href="${pageContext.request.contextPath}/admin/categories"
       class="nav-item ${pageContext.request.servletPath.contains('categor') ? 'active' : ''}">
      <i class="fas fa-tags"></i> Categories
    </a>
    <a href="${pageContext.request.contextPath}/admin/orders"
       class="nav-item ${pageContext.request.servletPath.contains('order') ? 'active' : ''}">
      <i class="fas fa-shopping-bag"></i> Orders
    </a>
    <a href="${pageContext.request.contextPath}/admin/promoCodes"
       class="nav-item ${pageContext.request.servletPath.contains('promo') ? 'active' : ''}">
      <i class="fas fa-tag"></i> Promo Codes
    </a>
    <a href="${pageContext.request.contextPath}/admin/users"
       class="nav-item ${pageContext.request.servletPath.contains('user') ? 'active' : ''}">
      <i class="fas fa-users"></i> Users
    </a>
    <hr/>
    <a href="${pageContext.request.contextPath}/logout"
       class="nav-item text-danger">
      <i class="fas fa-sign-out-alt"></i> Logout
    </a>
  </nav>
</aside>