<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Products — NEO-HUB</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body>
<%@ include file="../common/navbar.jsp" %>

<div class="page-header">
  <div class="container">
    <h1><i class="fas fa-boxes"></i> Products</h1>
    <p>Browse our full range of IoT components and kits</p>
  </div>
</div>

<div class="container layout-sidebar">

  <!-- Sidebar Filters -->
  <aside class="sidebar">
    <div class="sidebar-card">
      <h3><i class="fas fa-filter"></i> Filters</h3>

      <form action="${pageContext.request.contextPath}/products" method="get">
        <div class="filter-group">
          <label>Category</label>
          <select name="categoryId">
            <option value="">All Categories</option>
            <c:forEach var="cat" items="${categories}">
              <option value="${cat.id}"
                <c:if test="${cat.id == categoryId}">selected</c:if>>
                ${cat.name}
              </option>
            </c:forEach>
          </select>
        </div>

        <div class="filter-group">
          <label>Price Range (Rs.)</label>
          <div class="price-inputs">
            <input type="number" name="minPrice" placeholder="Min"
                   value="${minPrice}" min="0"/>
            <span>—</span>
            <input type="number" name="maxPrice" placeholder="Max"
                   value="${maxPrice}" min="0"/>
          </div>
        </div>

        <div class="filter-group">
          <label>Sort By</label>
          <select name="sortBy">
            <option value="">Newest First</option>
            <option value="price_asc"
              <c:if test="${sortBy == 'price_asc'}">selected</c:if>>
              Price: Low to High
            </option>
            <option value="price_desc"
              <c:if test="${sortBy == 'price_desc'}">selected</c:if>>
              Price: High to Low
            </option>
            <option value="name_asc"
              <c:if test="${sortBy == 'name_asc'}">selected</c:if>>
              Name: A to Z
            </option>
          </select>
        </div>

        <button type="submit" class="btn btn-primary btn-full">
          <i class="fas fa-search"></i> Apply Filters
        </button>
        <a href="${pageContext.request.contextPath}/products"
           class="btn btn-outline btn-full mt-2">
          <i class="fas fa-times"></i> Clear Filters
        </a>
      </form>
    </div>
  </aside>

  <!-- Products Grid -->
  <main class="products-main">

    <!-- Search Bar -->
    <div class="search-bar">
      <form action="${pageContext.request.contextPath}/products" method="get">
        <input type="text" name="keyword" placeholder="Search products..."
               value="${keyword}"/>
        <button type="submit" class="btn btn-primary">
          <i class="fas fa-search"></i> Search
        </button>
      </form>
    </div>

    <div class="results-info">
      <span>
        <strong>${products.size()}</strong> products found
        <c:if test="${not empty keyword}">
          for "<strong>${keyword}</strong>"
        </c:if>
      </span>
    </div>

    <c:choose>
      <c:when test="${empty products}">
        <div class="empty-state">
          <i class="fas fa-search"></i>
          <h3>No products found</h3>
          <p>Try different filters or search terms</p>
          <a href="${pageContext.request.contextPath}/products"
             class="btn btn-primary">View All Products</a>
        </div>
      </c:when>
      <c:otherwise>
        <div class="product-grid">
          <c:forEach var="product" items="${products}">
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
                <c:if test="${product.stock > 0 && product.stock <= 5}">
                  <span class="badge badge-low">
                    Only ${product.stock} left!
                  </span>
                </c:if>
              </div>
              <div class="product-info">
                <span class="product-category">${product.categoryName}</span>
                <h3>${product.name}</h3>
                <p class="product-desc">${product.description}</p>
                <div class="product-footer">
                  <span class="product-price">
                    Rs. <fmt:formatNumber value="${product.price}"
                         pattern="#,##0.00"/>
                  </span>
                  <div class="product-actions">
                    <a href="${pageContext.request.contextPath}/products?action=detail&id=${product.id}"
                       class="btn btn-outline btn-sm">
                      <i class="fas fa-eye"></i>
                    </a>
                    <c:if test="${product.stock > 0 && not empty sessionScope.loggedInUser && !sessionScope.loggedInUser.admin}">
                      <form action="${pageContext.request.contextPath}/user/cart"
                            method="post" style="display:inline">
                        <input type="hidden" name="action"    value="add"/>
                        <input type="hidden" name="productId" value="${product.id}"/>
                        <input type="hidden" name="quantity"  value="1"/>
                        <button type="submit" class="btn btn-primary btn-sm">
                          <i class="fas fa-cart-plus"></i>
                        </button>
                      </form>
                    </c:if>
                  </div>
                </div>
              </div>
            </div>
          </c:forEach>
        </div>
      </c:otherwise>
    </c:choose>
  </main>
</div>

<%@ include file="../common/footer.jsp" %>
</body>
</html>