<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>My Cart — NEO-HUB</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body>
<%@ include file="../common/navbar.jsp" %>

<div class="page-header">
  <div class="container">
    <h1><i class="fas fa-shopping-cart"></i> My Cart</h1>
  </div>
</div>

<div class="container mt-4">
  <c:choose>
    <c:when test="${empty cart.items}">
      <div class="empty-state">
        <i class="fas fa-shopping-cart"></i>
        <h2>Your cart is empty!</h2>
        <p>Add some IoT components to get started</p>
        <a href="${pageContext.request.contextPath}/products"
           class="btn btn-primary btn-lg">
          <i class="fas fa-shopping-bag"></i> Browse Products
        </a>
      </div>
    </c:when>
    <c:otherwise>
      <div class="cart-layout">

        <!-- Cart Items -->
        <div class="cart-items">
          <div class="cart-header">
            <span>Product</span>
            <span>Price</span>
            <span>Quantity</span>
            <span>Subtotal</span>
            <span>Action</span>
          </div>

          <c:forEach var="item" items="${cart.items}">
            <div class="cart-row">
              <!-- Product -->
              <div class="cart-product">
                <c:choose>
                  <c:when test="${not empty item.productImage}">
                    <img src="${pageContext.request.contextPath}/static/uploads/products/${item.productImage}"
                         alt="${item.productName}"/>
                  </c:when>
                  <c:otherwise>
                    <div class="cart-img-placeholder">
                      <i class="fas fa-microchip"></i>
                    </div>
                  </c:otherwise>
                </c:choose>
                <div>
                  <h4>${item.productName}</h4>
                  <small>Stock: ${item.availableStock}</small>
                </div>
              </div>

              <!-- Unit Price -->
              <div class="cart-price">
                Rs. <fmt:formatNumber value="${item.unitPrice}" pattern="#,##0.00"/>
              </div>

              <!-- Quantity -->
              <div class="cart-qty">
                <form action="${pageContext.request.contextPath}/user/cart"
                      method="post" class="qty-form">
                  <input type="hidden" name="action"     value="update"/>
                  <input type="hidden" name="cartItemId" value="${item.id}"/>
                  <div class="qty-control">
                    <button type="button"
                            onclick="changeQty(this, -1, ${item.availableStock})">−</button>
                    <input type="number" name="quantity"
                           value="${item.quantity}" min="1"
                           max="${item.availableStock}"
                           onchange="this.form.submit()"/>
                    <button type="button"
                            onclick="changeQty(this, 1, ${item.availableStock})">+</button>
                  </div>
                </form>
              </div>

              <!-- Subtotal -->
              <div class="cart-subtotal">
                Rs. <fmt:formatNumber value="${item.subtotal}" pattern="#,##0.00"/>
              </div>

              <!-- Remove -->
              <div class="cart-remove">
                <form action="${pageContext.request.contextPath}/user/cart"
                      method="post">
                  <input type="hidden" name="action"     value="remove"/>
                  <input type="hidden" name="cartItemId" value="${item.id}"/>
                  <button type="submit" class="btn-icon btn-danger"
                          title="Remove item">
                    <i class="fas fa-trash"></i>
                  </button>
                </form>
              </div>
            </div>
          </c:forEach>

          <!-- Cart Actions -->
          <div class="cart-actions">
            <a href="${pageContext.request.contextPath}/products"
               class="btn btn-outline">
              <i class="fas fa-arrow-left"></i> Continue Shopping
            </a>
            <form action="${pageContext.request.contextPath}/user/cart"
                  method="post">
              <input type="hidden" name="action" value="clear"/>
              <button type="submit" class="btn btn-danger"
                      onclick="return confirm('Clear cart?')">
                <i class="fas fa-trash"></i> Clear Cart
              </button>
            </form>
          </div>
        </div>

        <!-- Order Summary -->
        <div class="cart-summary">
          <div class="summary-card">
            <h3>Order Summary</h3>
            <div class="summary-row">
              <span>Items (${cart.totalItems})</span>
              <span>Rs. <fmt:formatNumber value="${cart.totalPrice}"
                         pattern="#,##0.00"/></span>
            </div>
            <div class="summary-row">
              <span>Delivery</span>
              <span class="text-success">Free</span>
            </div>
            <hr/>
            <div class="summary-row summary-total">
              <strong>Total</strong>
              <strong>Rs. <fmt:formatNumber value="${cart.totalPrice}"
                           pattern="#,##0.00"/></strong>
            </div>
            <a href="${pageContext.request.contextPath}/user/checkout"
               class="btn btn-primary btn-full btn-lg mt-3">
              <i class="fas fa-lock"></i> Proceed to Checkout
            </a>
            <div class="secure-badge mt-2">
              <i class="fas fa-shield-alt"></i>
              Secure Checkout — Pay with Khalti or COD
            </div>
          </div>
        </div>

      </div>
    </c:otherwise>
  </c:choose>
</div>

<%@ include file="../common/footer.jsp" %>
<script>
  function changeQty(btn, delta, maxStock) {
    const form  = btn.closest('.qty-form');
    const input = form.querySelector('input[name="quantity"]');
    let   val   = parseInt(input.value) + delta;
    if (val < 1)       val = 1;
    if (val > maxStock) val = maxStock;
    input.value = val;
    form.submit();
  }
</script>
</body>
</html>