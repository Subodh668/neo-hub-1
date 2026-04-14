<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>500 — Server Error | NEO-HUB</title>
  <%@ include file="import.jsp" %>
</head>
<body>
<div class="error-page">
  <div class="error-content">
    <div class="error-code error-500">500</div>
    <h1>Internal Server Error</h1>
    <p>Something went wrong on our end. We're working to fix it!</p>
    <a href="${pageContext.request.contextPath}/home"
       class="btn btn-primary btn-lg">
      <i class="fas fa-home"></i> Go Home
    </a>
  </div>
</div>
</body>
</html>