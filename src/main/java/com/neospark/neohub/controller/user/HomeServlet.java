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

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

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

        List<Product>  featuredProducts = productDao.getFeaturedProducts(8);
        List<Category> categories       = categoryDao.getActiveCategories();

        request.setAttribute("featuredProducts", featuredProducts);
        request.setAttribute("categories",       categories);
        request.getRequestDispatcher("/WEB-INF/views/user/userHome.jsp")
               .forward(request, response);
    }
}