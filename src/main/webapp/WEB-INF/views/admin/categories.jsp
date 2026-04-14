<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Categories — NEO-HUB Admin</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body class="admin-body">
<%@ include file="adminSidebar.jsp" %>

<div class="admin-main">
  <div class="admin-topbar">
    <h2><i class="fas fa-tags"></i> Categories</h2>
    <button class="btn btn-primary" onclick="toggleModal('addModal')">
      <i class="fas fa-plus"></i> Add Category
    </button>
  </div>

  <div class="admin-content">

    <c:if test="${not empty param.success}">
      <div class="alert alert-success">${param.success}</div>
    </c:if>
    <c:if test="${not empty error}">
      <div class="alert alert-danger">${error}</div>
    </c:if>

    <div class="table-card">
      <table class="admin-table">
        <thead>
          <tr>
            <th>#</th>
            <th>Image</th>
            <th>Name</th>
            <th>Description</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="cat" items="${categories}" varStatus="s">
            <tr>
              <td>${s.count}</td>
              <td>
                <c:choose>
                  <c:when test="${not empty cat.image}">
                    <img src="${pageContext.request.contextPath}/static/uploads/categories/${cat.image}"
                         class="table-img" alt="${cat.name}"/>
                  </c:when>
                  <c:otherwise>
                    <div class="table-img-placeholder">
                      <i class="fas fa-tags"></i>
                    </div>
                  </c:otherwise>
                </c:choose>
              </td>
              <td><strong>${cat.name}</strong></td>
              <td>${cat.description}</td>
              <td>
                <a href="${pageContext.request.contextPath}/admin/categories?action=toggle&id=${cat.id}&status=${cat.active}"
                   class="badge ${cat.active ? 'badge-success' : 'badge-danger'}">
                  ${cat.active ? 'Active' : 'Inactive'}
                </a>
              </td>
              <td>
                <div class="action-btns">
                  <a href="${pageContext.request.contextPath}/admin/categories?action=delete&id=${cat.id}"
                     class="btn btn-danger btn-sm"
                     onclick="return confirm('Delete this category?')">
                    <i class="fas fa-trash"></i>
                  </a>
                </div>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </div>
</div>

<!-- Add Category Modal -->
<div id="addModal" class="modal" style="display:none">
  <div class="modal-content">
    <div class="modal-header">
      <h3>Add Category</h3>
      <button onclick="toggleModal('addModal')" class="modal-close">
        <i class="fas fa-times"></i>
      </button>
    </div>
    <form action="${pageContext.request.contextPath}/admin/categories"
          method="post" enctype="multipart/form-data">
      <input type="hidden" name="action" value="add"/>
      <div class="form-group">
        <label>Category Name *</label>
        <input type="text" name="name" required
               placeholder="e.g. Arduino"/>
      </div>
      <div class="form-group">
        <label>Description</label>
        <textarea name="description" rows="3"
                  placeholder="Short description..."></textarea>
      </div>
      <div class="form-group">
        <label>Image</label>
        <input type="file" name="image" accept="image/*"/>
      </div>
      <div class="form-actions">
        <button type="submit" class="btn btn-primary">
          <i class="fas fa-save"></i> Add Category
        </button>
        <button type="button" class="btn btn-outline"
                onclick="toggleModal('addModal')">Cancel</button>
      </div>
    </form>
  </div>
</div>

<script>
  function toggleModal(id) {
    const m = document.getElementById(id);
    m.style.display = m.style.display === 'none' ? 'flex' : 'none';
  }
</script>
</body>
</html>