<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<nav class="navbar">
  <div class="nav-container"> <!-- Logo --> <a href="${pageContext.request.contextPath}/home"
                                               class="nav-logo"> <i class="fas fa-microchip"></i> NEO-HUB </a> <!-- Nav Links -->
    <ul class="nav-links">
      <li><a href="${pageContext.request.contextPath}/home">Home</a></li>
      <li><a href="${pageContext.request.contextPath}/products">Products</a></li>
      <li><a href="${pageContext.request.contextPath}/about">About</a></li>
      <li><a href="${pageContext.request.contextPath}/contact">Contact</a></li>
    </ul> <!-- Nav Actions -->
    <div class="nav-actions">
      <c:choose>
        <c:when test="${not empty sessionScope.loggedInUser}">
          <c:if test="${not sessionScope.loggedInUser.admin}"> <!-- Cart --> <a
                  href="${pageContext.request.contextPath}/user/cart" class="nav-icon-btn"> <i
                  class="fas fa-shopping-cart"></i> </a> </c:if> <!-- User Dropdown -->
          <div class="dropdown"> <button class="dropdown-toggle"> <i class="fas fa-user-circle"></i>
              ${sessionScope.loggedInUser.fullName} <i class="fas fa-chevron-down"></i> </button>
            <div class="dropdown-menu">
              <c:choose>
                <c:when test="${sessionScope.loggedInUser.admin}"> <a
                        href="${pageContext.request.contextPath}/admin/dashboard"> <i
                        class="fas fa-tachometer-alt"></i> Dashboard </a> <a
                        href="${pageContext.request.contextPath}/admin/products"> <i
                        class="fas fa-box"></i> Products </a> <a
                        href="${pageContext.request.contextPath}/admin/orders"> <i
                        class="fas fa-shopping-bag"></i> Orders </a> </c:when>
                <c:otherwise> <a href="${pageContext.request.contextPath}/user/profile"> <i
                        class="fas fa-user"></i> My Profile </a> <a
                        href="${pageContext.request.contextPath}/user/orders"> <i
                        class="fas fa-box"></i> My Orders </a> </c:otherwise>
              </c:choose>
              <hr /> <a href="${pageContext.request.contextPath}/logout" class="text-danger"> <i
                    class="fas fa-sign-out-alt"></i> Logout </a>
            </div>
          </div>
        </c:when>
        <c:otherwise> <a href="${pageContext.request.contextPath}/login"
                         class="btn btn-outline">Login</a> <a href="${pageContext.request.contextPath}/register"
                                                              class="btn btn-primary">Register</a> </c:otherwise>
      </c:choose>
    </div> <!-- Mobile Toggle --> <button class="nav-toggle" id="navToggle"> <i class="fas fa-bars"></i>
    </button>
  </div>
</nav>