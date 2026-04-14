package com.neospark.neohub.controller.user;

import com.neospark.neohub.dao.*;
import com.neospark.neohub.model.Category;
import com.neospark.neohub.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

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

        if ("detail".equals(action)) {
            showProductDetail(request, response);
        } else {
            showProductList(request, response);
        }
    }

    private void showProductList(HttpServletRequest request,
                                 HttpServletResponse response)
            throws ServletException, IOException {

        String keyword    = request.getParameter("keyword");
        String categoryId = request.getParameter("categoryId");
        String minPrice   = request.getParameter("minPrice");
        String maxPrice   = request.getParameter("maxPrice");
        String sortBy     = request.getParameter("sortBy");

        List<Product>  products   = null;
        List<Category> categories = categoryDao.getActiveCategories();

        boolean isFiltered = (categoryId != null && !categoryId.isEmpty())
                          || (minPrice   != null && !minPrice.isEmpty())
                          || (maxPrice   != null && !maxPrice.isEmpty());

        if (keyword != null && !keyword.trim().isEmpty()) {
            products = productDao.searchProducts(keyword.trim());
            request.setAttribute("keyword", keyword);

        } else if (isFiltered) {
            int    catId = categoryId != null && !categoryId.isEmpty()
                         ? Integer.parseInt(categoryId) : 0;
            double min   = minPrice   != null && !minPrice.isEmpty()
                         ? Double.parseDouble(minPrice) : 0;
            double max   = maxPrice   != null && !maxPrice.isEmpty()
                         ? Double.parseDouble(maxPrice) : 999999;
            products = productDao.filterProducts(catId, min, max, sortBy);

        } else {
            products = productDao.getActiveProducts();
        }

        request.setAttribute("products",   products);
        request.setAttribute("categories", categories);
        request.setAttribute("categoryId", categoryId);
        request.setAttribute("minPrice",   minPrice);
        request.setAttribute("maxPrice",   maxPrice);
        request.setAttribute("sortBy",     sortBy);

        request.getRequestDispatcher("/WEB-INF/views/user/products.jsp")
               .forward(request, response);
    }

    private void showProductDetail(HttpServletRequest request,
                                   HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        int     productId = Integer.parseInt(idParam);
        Product product   = productDao.getProductById(productId);

        if (product == null || !product.isActive()) {
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        // Related products in same category
        List<Product> related = productDao.getProductsByCategory(product.getCategoryId());
        related.removeIf(p -> p.getId() == product.getId());
        if (related.size() > 4) related = related.subList(0, 4);

        request.setAttribute("product", product);
        request.setAttribute("related", related);
        request.getRequestDispatcher("/WEB-INF/views/user/productDetail.jsp")
               .forward(request, response);
    }
}