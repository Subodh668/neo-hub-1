<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Users — NEO-HUB Admin</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body class="admin-body">
<%@ include file="adminSidebar.jsp" %>

<div class="admin-main">
  <div class="admin-topbar">
    <h2><i class="fas fa-users"></i> Users</h2>
  </div>

  <div class="admin-content">
    <div class="table-card">
      <table class="admin-table">
        <thead>
          <tr>
            <th>#</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Joined</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:choose>
            <c:when test="${empty users}">
              <tr>
                <td colspan="7" class="text-center">No users found</td>
              </tr>
            </c:when>
            <c:otherwise>
              <c:forEach var="u" items="${users}" varStatus="s">
                <tr>
                  <td>${s.count}</td>
                  <td>
                    <div class="user-cell">
                      <div class="user-avatar-sm">
                        ${u.fullName.charAt(0)}
                      </div>
                      ${u.fullName}
                    </div>
                  </td>
                  <td>${u.email}</td>
                  <td>${not empty u.phone ? u.phone : '—'}</td>
                  <td>
                    <fmt:formatDate value="${u.createdAt}"
                                    pattern="dd MMM yyyy"/>
                  </td>
                  <td>
                    <a href="${pageContext.request.contextPath}/admin/users?action=toggle&id=${u.id}&status=${u.active}"
                       class="badge ${u.active ? 'badge-success' : 'badge-danger'}">
                      ${u.active ? 'Active' : 'Inactive'}
                    </a>
                  </td>
                  <td>
                    <a href="${pageContext.request.contextPath}/admin/users?action=detail&id=${u.id}"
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