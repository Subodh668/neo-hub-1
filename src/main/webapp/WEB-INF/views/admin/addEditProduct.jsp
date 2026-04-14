<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>${not empty product ? 'Edit' : 'Add'} Product — NEO-HUB Admin</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body class="admin-body">
<%@ include file="adminSidebar.jsp" %>

<div class="admin-main">
  <div class="admin-topbar">
    <h2>
      <i class="fas fa-${not empty product ? 'edit' : 'plus'}"></i>
      ${not empty product ? 'Edit Product' : 'Add New Product'}
    </h2>
    <a href="${pageContext.request.contextPath}/admin/products"
       class="btn btn-outline">
      <i class="fas fa-arrow-left"></i> Back
    </a>
  </div>

  <div class="admin-content">
    <div class="form-card">

      <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
      </c:if>

      <form action="${pageContext.request.contextPath}/admin/products"
            method="post" enctype="multipart/form-data">
        <input type="hidden" name="action"
               value="${not empty product ? 'edit' : 'add'}"/>
        <c:if test="${not empty product}">
          <input type="hidden" name="productId" value="${product.id}"/>
        </c:if>

        <div class="form-row">
          <div class="form-group">
            <label>Product Name *</label>
            <input type="text" name="name" required
                   value="${product.name}"
                   placeholder="e.g. Arduino Uno R3"/>
          </div>
          <div class="form-group">
            <label>Category *</label>
            <select name="categoryId" required>
              <option value="">Select Category</option>
              <c:forEach var="cat" items="${categories}">
                <option value="${cat.id}"
                  <c:if test="${cat.id == product.categoryId}">selected</c:if>>
                  ${cat.name}
                </option>
              </c:forEach>
            </select>
          </div>
        </div>

        <div class="form-group">
          <label>Description</label>
          <textarea name="description" rows="4"
                    placeholder="Product description...">${product.description}</textarea>
        </div>

        <div class="form-row">
          <div class="form-group">
            <label>Price (Rs.) *</label>
            <input type="number" name="price" required
                   step="0.01" min="0"
                   value="${product.price}"
                   placeholder="0.00"/>
          </div>
          <div class="form-group">
            <label>Stock Quantity *</label>
            <input type="number" name="stock" required
                   min="0" value="${not empty product ? product.stock : 0}"/>
          </div>
        </div>

        <div class="form-group">
          <label>Product Image</label>
          <div class="image-upload-area">
            <c:if test="${not empty product.image}">
              <img src="${pageContext.request.contextPath}/static/uploads/products/${product.image}"
                   class="preview-img" id="imagePreview"
                   alt="Current image"/>
            </c:if>
            <c:if test="${empty product.image}">
              <img id="imagePreview" style="display:none"
                   class="preview-img"/>
            </c:if>
            <input type="file" name="image" accept="image/*"
                   onchange="previewImage(this)"/>
            <small>JPG, PNG — Max 5MB</small>
          </div>
        </div>

        <div class="form-actions">
          <button type="submit" class="btn btn-primary btn-lg">
            <i class="fas fa-save"></i>
            ${not empty product ? 'Update Product' : 'Add Product'}
          </button>
          <a href="${pageContext.request.contextPath}/admin/products"
             class="btn btn-outline btn-lg">Cancel</a>
        </div>
      </form>
    </div>
  </div>
</div>

<script>
  function previewImage(input) {
    const preview = document.getElementById('imagePreview');
    if (input.files && input.files[0]) {
      const reader = new FileReader();
      reader.onload = e => {
        preview.src     = e.target.result;
        preview.style.display = 'block';
      };
      reader.readAsDataURL(input.files[0]);
    }
  }
</script>
</body>
</html>