<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Payment Failed — NEO-HUB</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body>
<%@ include file="../common/navbar.jsp" %>

<div class="container mt-5">
  <div class="failure-container">
    <div class="failure-icon">
      <i class="fas fa-times-circle"></i>
    </div>
    <h1>Payment Failed</h1>
    <p>Oops! Something went wrong with your payment.</p>
    <p class="text-muted">Don't worry — your order was not placed.
       Please try again or use Cash on Delivery.</p>

    <div class="success-actions">
      <a href="${pageContext.request.contextPath}/user/checkout"
         class="btn btn-primary btn-lg">
        <i class="fas fa-redo"></i> Try Again
      </a>
      <a href="${pageContext.request.contextPath}/user/cart"
         class="btn btn-outline btn-lg">
        <i class="fas fa-shopping-cart"></i> Back to Cart
      </a>
    </div>
  </div>
</div>

<%@ include file="../common/footer.jsp" %>
</body>
</html>