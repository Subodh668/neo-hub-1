<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>NEO-HUB — IoT Marketplace</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body>

<%@ include file="../common/navbar.jsp" %>

<!-- Hero Section -->
<section class="hero">
  <div class="hero-content">
    <span class="hero-badge">
      <i class="fas fa-bolt"></i> Nepal's #1 IoT Marketplace
    </span>
    <h1>Power Your IoT Projects<br/>with NEO-HUB</h1>
    <p>Arduino, ESP32, Sensors, Modules and complete
       IoT project kits — all in one place.
       Fast delivery across Nepal.</p>
    <div class="hero-btns">
      <a href="${pageContext.request.contextPath}/products"
         class="btn btn-primary btn-lg">
        <i class="fas fa-shopping-bag"></i> Shop Now
      </a>
      <a href="${pageContext.request.contextPath}/products?categoryId=6"
         class="btn btn-outline btn-lg">
        <i class="fas fa-boxes"></i> View IoT Kits
      </a>
    </div>
    <div class="hero-stats">
      <div class="stat">
        <strong>500+</strong><span>Products</span>
      </div>
      <div class="stat">
        <strong>1000+</strong><span>Customers</span>
      </div>
      <div class="stat">
        <strong>77+</strong><span>Districts</span>
      </div>
    </div>
  </div>
  <div class="hero-image">
    <div class="hero-blob">
      <i class="fas fa-microchip hero-icon"></i>
    </div>
  </div>
</section>

<!-- Categories Section -->
<section class="section">
  <div class="container">
    <div class="section-header">
      <h2>Shop by Category</h2>
      <p>Find exactly what you need for your IoT project</p>
    </div>
    <div class="category-grid">
      <c:forEach var="cat" items="${categories}">
        <a href="${pageContext.request.contextPath}/products?categoryId=${cat.id}"
           class="category-card">
          <div class="category-icon">
            <i class="fas fa-microchip"></i>
          </div>
          <span>${cat.name}</span>
        </a>
      </c:forEach>
    </div>
  </div>
</section>

<!-- Featured Products -->
<section class="section section-gray">
  <div class="container">
    <div class="section-header">
      <h2>Featured Products</h2>
      <p>Popular IoT components and kits</p>
    </div>
    <div class="product-grid">
      <c:forEach var="product" items="${featuredProducts}">
        <div class="product-card">
          <div class="product-image">
            <c:choose>
              <c:when test="${not empty product.image}">
                <img src="${pageContext.request.contextPath}/static/uploads/products/${product.image}"
                     alt="${product.name}"/>
              </c:when>
              <c:otherwise>
                <div class="product-img-placeholder">
                  <i class="fas fa-microchip"></i>
                </div>
              </c:otherwise>
            </c:choose>
            <c:if test="${product.stock == 0}">
              <span class="badge badge-out">Out of Stock</span>
            </c:if>
          </div>
          <div class="product-info">
            <span class="product-category">${product.categoryName}</span>
            <h3>${product.name}</h3>
            <div class="product-footer">
              <span class="product-price">
                Rs. <fmt:formatNumber value="${product.price}"
                     pattern="#,##0.00"/>
              </span>
              <c:choose>
                <c:when test="${product.stock > 0}">
                  <a href="${pageContext.request.contextPath}/products?action=detail&id=${product.id}"
                     class="btn btn-primary btn-sm">
                    <i class="fas fa-eye"></i> View
                  </a>
                </c:when>
                <c:otherwise>
                  <button class="btn btn-disabled btn-sm" disabled>
                    Out of Stock
                  </button>
                </c:otherwise>
              </c:choose>
            </div>
          </div>
        </div>
      </c:forEach>
    </div>
    <div class="text-center mt-4">
      <a href="${pageContext.request.contextPath}/products"
         class="btn btn-outline btn-lg">
        View All Products <i class="fas fa-arrow-right"></i>
      </a>
    </div>
  </div>
</section>

<!-- Features Section -->
<section class="section">
  <div class="container">
    <div class="features-grid">
      <div class="feature-box">
        <i class="fas fa-truck"></i>
        <h3>Fast Delivery</h3>
        <p>Delivery across all 77 districts of Nepal</p>
      </div>
      <div class="feature-box">
        <i class="fas fa-shield-alt"></i>
        <h3>Secure Payment</h3>
        <p>Pay safely with Khalti or Cash on Delivery</p>
      </div>
      <div class="feature-box">
        <i class="fas fa-star"></i>
        <h3>Reward Points</h3>
        <p>Earn points on every purchase and save more</p>
      </div>
      <div class="feature-box">
        <i class="fas fa-headset"></i>
        <h3>Expert Support</h3>
        <p>Technical help from IoT experts</p>
      </div>
    </div>
  </div>
</section>

<%@ include file="../common/footer.jsp" %>
</body>
</html>