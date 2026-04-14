package com.neospark.neohub.controller.admin;

import com.neospark.neohub.dao.*;
import com.neospark.neohub.model.Category;
import com.neospark.neohub.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@WebServlet("/admin/products")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
public class AdminProductServlet extends HttpServlet {

    private ProductDao  productDao;
    private CategoryDao categoryDao;

    @Override
    public void init() throws ServletException {
        productDao  = new ProductDaoImpl();
        categoryDao = new CategoryDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action != null ? action : "list") {
            case "add":
                showAddForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                handleDelete(request, response);
                break;
            case "toggle":
                handleToggleStatus(request, response);
                break;
            default:
                showProductList(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            handleAddProduct(request, response);
        } else if ("edit".equals(action)) {
            handleEditProduct(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/products");
        }
    }

    private void showProductList(HttpServletRequest request,
                                  HttpServletResponse response)
            throws ServletException, IOException {

        List<Product> products = productDao.getAllProducts();
        request.setAttribute("products", products);
        request.getRequestDispatcher("/WEB-INF/views/admin/products.jsp")
               .forward(request, response);
    }

    private void showAddForm(HttpServletRequest request,
                              HttpServletResponse response)
            throws ServletException, IOException {

        List<Category> categories = categoryDao.getAllCategories();
        request.setAttribute("categories", categories);
        request.getRequestDispatcher("/WEB-INF/views/admin/addEditProduct.jsp")
               .forward(request, response);
    }

    private void showEditForm(HttpServletRequest request,
                               HttpServletResponse response)
            throws ServletException, IOException {

        int     productId  = Integer.parseInt(request.getParameter("id"));
        Product product    = productDao.getProductById(productId);
        List<Category> categories = categoryDao.getAllCategories();

        request.setAttribute("product",    product);
        request.setAttribute("categories", categories);
        request.getRequestDispatcher("/WEB-INF/views/admin/addEditProduct.jsp")
               .forward(request, response);
    }

    private void handleAddProduct(HttpServletRequest request,
                                   HttpServletResponse response)
            throws ServletException, IOException {

        String name        = request.getParameter("name");
        String description = request.getParameter("description");
        String price       = request.getParameter("price");
        String stock       = request.getParameter("stock");
        String categoryId  = request.getParameter("categoryId");

        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(new BigDecimal(price));
        product.setStock(Integer.parseInt(stock));
        product.setCategoryId(Integer.parseInt(categoryId));

        // Handle image upload
        Part filePart = request.getPart("image");
        if (filePart != null && filePart.getSize() > 0) {
            String imageName = saveProductImage(filePart);
            product.setImage(imageName);
        }

        if (productDao.addProduct(product)) {
            response.sendRedirect(request.getContextPath()
                    + "/admin/products?success=Product added successfully");
        } else {
            List<Category> categories = categoryDao.getAllCategories();
            request.setAttribute("error",      "Failed to add product");
            request.setAttribute("categories", categories);
            request.getRequestDispatcher("/WEB-INF/views/admin/addEditProduct.jsp")
                   .forward(request, response);
        }
    }

    private void handleEditProduct(HttpServletRequest request,
                                    HttpServletResponse response)
            throws ServletException, IOException {

        int    productId   = Integer.parseInt(request.getParameter("productId"));
        String name        = request.getParameter("name");
        String description = request.getParameter("description");
        String price       = request.getParameter("price");
        String stock       = request.getParameter("stock");
        String categoryId  = request.getParameter("categoryId");

        Product product = productDao.getProductById(productId);
        product.setName(name);
        product.setDescription(description);
        product.setPrice(new BigDecimal(price));
        product.setStock(Integer.parseInt(stock));
        product.setCategoryId(Integer.parseInt(categoryId));

        // Handle new image upload
        Part filePart = request.getPart("image");
        if (filePart != null && filePart.getSize() > 0) {
            String imageName = saveProductImage(filePart);
            productDao.updateProductImage(productId, imageName);
        }

        if (productDao.updateProduct(product)) {
            response.sendRedirect(request.getContextPath()
                    + "/admin/products?success=Product updated successfully");
        } else {
            request.setAttribute("error",   "Failed to update product");
            request.setAttribute("product", product);
            request.getRequestDispatcher("/WEB-INF/views/admin/addEditProduct.jsp")
                   .forward(request, response);
        }
    }

    private void handleDelete(HttpServletRequest request,
                               HttpServletResponse response) throws IOException {
        int productId = Integer.parseInt(request.getParameter("id"));
        productDao.deleteProduct(productId);
        response.sendRedirect(request.getContextPath() + "/admin/products");
    }

    private void handleToggleStatus(HttpServletRequest request,
                                     HttpServletResponse response) throws IOException {
        int     productId = Integer.parseInt(request.getParameter("id"));
        boolean isActive  = Boolean.parseBoolean(request.getParameter("status"));
        productDao.toggleStatus(productId, !isActive);
        response.sendRedirect(request.getContextPath() + "/admin/products");
    }

    private String saveProductImage(Part filePart) throws IOException {
        String fileName    = filePart.getSubmittedFileName();
        String extension   = fileName.substring(fileName.lastIndexOf("."));
        String newFileName = "product_" + UUID.randomUUID() + extension;
        String uploadDir   = getServletContext().getRealPath("/static/uploads/products/");
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();
        filePart.write(uploadDir + File.separator + newFileName);
        return newFileName;
    }
}