<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Checkout — NEO-HUB</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body>
<%@ include file="../common/navbar.jsp" %>

<div class="page-header">
  <div class="container">
    <h1><i class="fas fa-credit-card"></i> Checkout</h1>
  </div>
</div>

<div class="container mt-4">
  <div class="checkout-layout">

    <!-- Checkout Form -->
    <div class="checkout-form">

      <!-- Delivery Details -->
      <div class="checkout-card">
        <h3><i class="fas fa-map-marker-alt"></i> Delivery Address</h3>
        <form action="${pageContext.request.contextPath}/user/checkout"
              method="post" id="checkoutForm">
          <input type="hidden" name="action" value="placeOrder"/>

          <div class="form-row">
            <div class="form-group">
              <label>Province</label>
              <select name="province" required>
                <option value="">Select Province</option>
                <option value="Koshi"
                  <c:if test="${user.province == 'Koshi'}">selected</c:if>>
                  Koshi
                </option>
                <option value="Madhesh"
                  <c:if test="${user.province == 'Madhesh'}">selected</c:if>>
                  Madhesh
                </option>
                <option value="Bagmati"
                  <c:if test="${user.province == 'Bagmati'}">selected</c:if>>
                  Bagmati
                </option>
                <option value="Gandaki"
                  <c:if test="${user.province == 'Gandaki'}">selected</c:if>>
                  Gandaki
                </option>
                <option value="Lumbini"
                  <c:if test="${user.province == 'Lumbini'}">selected</c:if>>
                  Lumbini
                </option>
                <option value="Karnali"
                  <c:if test="${user.province == 'Karnali'}">selected</c:if>>
                  Karnali
                </option>
                <option value="Sudurpashchim"
                  <c:if test="${user.province == 'Sudurpashchim'}">selected</c:if>>
                  Sudurpashchim
                </option>
              </select>
            </div>
            <div class="form-group">
              <label>District</label>
              <input type="text" name="district" required
                     placeholder="e.g. Kathmandu"
                     value="${user.district}"/>
            </div>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>City / Municipality</label>
              <input type="text" name="city" required
                     placeholder="e.g. Kathmandu"
                     value="${user.city}"/>
            </div>
            <div class="form-group">
              <label>Ward No.</label>
              <input type="text" name="ward"
                     placeholder="e.g. 10"
                     value="${user.ward}"/>
            </div>
          </div>

          <div class="form-group">
            <label>Street Address</label>
            <input type="text" name="street"
                   placeholder="Street name / area"
                   value="${user.street}"/>
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>Landmark (optional)</label>
              <input type="text" name="landmark"
                     placeholder="Near..."
                     value="${user.landmark}"/>
            </div>
            <div class="form-group">
              <label>Phone Number</label>
              <input type="text" name="phone" required
                     placeholder="+977-98XXXXXXXX"
                     value="${user.phone}"/>
            </div>
          </div>

          <div class="form-group">
            <label>Order Notes (optional)</label>
            <textarea name="notes" rows="2"
                      placeholder="Any special instructions..."></textarea>
          </div>
        </form>
      </div>

      <!-- Promo Code -->
      <div class="checkout-card">
        <h3><i class="fas fa-tag"></i> Promo Code</h3>
        <form action="${pageContext.request.contextPath}/user/checkout"
              method="post" class="promo-form">
          <input type="hidden" name="action" value="applyPromo"/>
          <div class="promo-input">
            <input type="text" name="promoCode"
                   placeholder="Enter promo code"
                   value="${param.promoCode}"
                   style="text-transform:uppercase"/>
            <button type="submit" class="btn btn-outline">
              Apply
            </button>
          </div>
        </form>
        <c:if test="${not empty promoError}">
          <p class="text-danger mt-1">
            <i class="fas fa-times"></i> ${promoError}
          </p>
        </c:if>
        <c:if test="${not empty promoSuccess}">
          <p class="text-success mt-1">
            <i class="fas fa-check"></i> ${promoSuccess}
          </p>
        </c:if>
      </div>

      <!-- Reward Points -->
      <c:if test="${pointsBalance > 0}">
        <div class="checkout-card">
          <h3><i class="fas fa-star"></i> Reward Points</h3>
          <p>You have <strong>${pointsBalance} points</strong>
             (worth Rs. ${pointsBalance})</p>
          <label class="checkbox-label">
            <input type="checkbox" form="checkoutForm"
                   name="usePoints" value="true"/>
            Use all my reward points for this order
          </label>
        </div>
      </c:if>

      <!-- Payment Method -->
      <div class="checkout-card">
        <h3><i class="fas fa-credit-card"></i> Payment Method</h3>
        <div class="payment-options">
          <label class="payment-option">
            <input type="radio" form="checkoutForm"
                   name="paymentMethod"
                   value="CASH_ON_DELIVERY" checked/>
            <div class="payment-card">
              <i class="fas fa-money-bill-wave"></i>
              <div>
                <strong>Cash on Delivery</strong>
                <small>Pay when you receive</small>
              </div>
            </div>
          </label>
          <label class="payment-option">
            <input type="radio" form="checkoutForm"
                   name="paymentMethod" value="KHALTI"/>
            <div class="payment-card">
              <i class="fas fa-wallet" style="color:#5C2D91"></i>
              <div>
                <strong>Khalti Wallet</strong>
                <small>Fast & secure online payment</small>
              </div>
            </div>
          </label>
        </div>

        <!-- Hidden promo fields -->
        <input type="hidden" form="checkoutForm" name="promoCode"
               value="${promoCode.code}"/>

        <button type="submit" form="checkoutForm"
                class="btn btn-primary btn-full btn-lg mt-3">
          <i class="fas fa-shopping-bag"></i> Place Order
        </button>
      </div>
    </div>

    <!-- Order Summary -->
    <div class="checkout-summary">
      <div class="summary-card sticky">
        <h3>Order Summary</h3>
        <c:forEach var="item" items="${cart.items}">
          <div class="summary-item">
            <span>${item.productName} × ${item.quantity}</span>
            <span>Rs. <fmt:formatNumber value="${item.subtotal}"
                       pattern="#,##0.00"/></span>
          </div>
        </c:forEach>
        <hr/>
        <div class="summary-row">
          <span>Subtotal</span>
          <span>Rs. <fmt:formatNumber value="${cart.totalPrice}"
                     pattern="#,##0.00"/></span>
        </div>
        <c:if test="${not empty promoDiscount}">
          <div class="summary-row text-success">
            <span>Promo Discount</span>
            <span>− Rs. <fmt:formatNumber value="${promoDiscount}"
                         pattern="#,##0.00"/></span>
          </div>
        </c:if>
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
      </div>
    </div>

  </div>
</div>

<%@ include file="../common/footer.jsp" %>
</body>
</html>