package com.neospark.neohub.controller.admin;

import com.neospark.neohub.dao.CategoryDao;
import com.neospark.neohub.dao.CategoryDaoImpl;
import com.neospark.neohub.model.Category;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@WebServlet("/admin/categories")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024)
public class AdminCategoryServlet extends HttpServlet {

    private CategoryDao categoryDao;

    @Override
    public void init() throws ServletException {
        categoryDao = new CategoryDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action != null ? action : "list") {
            case "delete":
                handleDelete(request, response);
                break;
            case "toggle":
                handleToggle(request, response);
                break;
            default:
                showCategoryList(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            handleAdd(request, response);
        } else if ("edit".equals(action)) {
            handleEdit(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/categories");
        }
    }

    private void showCategoryList(HttpServletRequest request,
                                   HttpServletResponse response)
            throws ServletException, IOException {

        List<Category> categories = categoryDao.getAllCategories();
        request.setAttribute("categories", categories);
        request.getRequestDispatcher("/WEB-INF/views/admin/categories.jsp")
               .forward(request, response);
    }

    private void handleAdd(HttpServletRequest request,
                            HttpServletResponse response)
            throws IOException, ServletException {

        Category category = new Category();
        category.setName(request.getParameter("name"));
        category.setDescription(request.getParameter("description"));

        Part filePart = request.getPart("image");
        if (filePart != null && filePart.getSize() > 0) {
            category.setImage(saveCategoryImage(filePart));
        }

        if (categoryDao.addCategory(category)) {
            response.sendRedirect(request.getContextPath()
                    + "/admin/categories?success=Category added!");
        } else {
            request.setAttribute("error", "Failed to add category");
            showCategoryList(request, response);
        }
    }

    private void handleEdit(HttpServletRequest request,
                             HttpServletResponse response)
            throws IOException, ServletException {

        int id = Integer.parseInt(request.getParameter("categoryId"));
        Category category = categoryDao.getCategoryById(id);
        category.setName(request.getParameter("name"));
        category.setDescription(request.getParameter("description"));

        Part filePart = request.getPart("image");
        if (filePart != null && filePart.getSize() > 0) {
            category.setImage(saveCategoryImage(filePart));
        }

        if (categoryDao.updateCategory(category)) {
            response.sendRedirect(request.getContextPath()
                    + "/admin/categories?success=Category updated!");
        } else {
            request.setAttribute("error", "Failed to update category");
            showCategoryList(request, response);
        }
    }

    private void handleDelete(HttpServletRequest request,
                               HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        categoryDao.deleteCategory(id);
        response.sendRedirect(request.getContextPath() + "/admin/categories");
    }

    private void handleToggle(HttpServletRequest request,
                               HttpServletResponse response) throws IOException {
        int     id       = Integer.parseInt(request.getParameter("id"));
        boolean isActive = Boolean.parseBoolean(request.getParameter("status"));
        categoryDao.toggleStatus(id, !isActive);
        response.sendRedirect(request.getContextPath() + "/admin/categories");
    }

    private String saveCategoryImage(Part filePart) throws IOException {
        String fileName    = filePart.getSubmittedFileName();
        String extension   = fileName.substring(fileName.lastIndexOf("."));
        String newFileName = "category_" + UUID.randomUUID() + extension;
        String uploadDir   = getServletContext().getRealPath("/static/uploads/categories/");
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();
        filePart.write(uploadDir + File.separator + newFileName);
        return newFileName;
    }
}