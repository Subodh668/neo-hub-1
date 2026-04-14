package com.neospark.neohub.controller.admin;

import com.neospark.neohub.dao.UserDao;
import com.neospark.neohub.dao.UserDaoImpl;
import com.neospark.neohub.dao.UserPointsDao;
import com.neospark.neohub.dao.UserPointsDaoImpl;
import com.neospark.neohub.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {

    private UserDao       userDao;
    private UserPointsDao userPointsDao;

    @Override
    public void init() throws ServletException {
        userDao       = new UserDaoImpl();
        userPointsDao = new UserPointsDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        switch (action != null ? action : "list") {
            case "toggle":
                handleToggleStatus(request, response);
                break;
            case "detail":
                showUserDetail(request, response);
                break;
            default:
                showUserList(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if ("addPoints".equals(action)) {
            handleAddPoints(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/users");
        }
    }

    private void showUserList(HttpServletRequest request,
                               HttpServletResponse response)
            throws ServletException, IOException {

        List<User> users = userDao.getAllUsers();
        request.setAttribute("users", users);
        request.getRequestDispatcher("/WEB-INF/views/admin/users.jsp")
               .forward(request, response);
    }

    private void showUserDetail(HttpServletRequest request,
                                 HttpServletResponse response)
            throws ServletException, IOException {

        int  userId = Integer.parseInt(request.getParameter("id"));
        User user   = userDao.findUserById(userId);
        int  points = userPointsDao.getPointsBalance(userId);

        request.setAttribute("user",   user);
        request.setAttribute("points", points);
        request.setAttribute("pointsHistory",
                userPointsDao.getPointsHistory(userId));
        request.getRequestDispatcher("/WEB-INF/views/admin/userDetail.jsp")
               .forward(request, response);
    }

    private void handleToggleStatus(HttpServletRequest request,
                                     HttpServletResponse response)
            throws IOException {

        int     userId   = Integer.parseInt(request.getParameter("id"));
        boolean isActive = Boolean.parseBoolean(request.getParameter("status"));
        userDao.toggleUserStatus(userId, !isActive);
        response.sendRedirect(request.getContextPath() + "/admin/users");
    }

    private void handleAddPoints(HttpServletRequest request,
                                  HttpServletResponse response)
            throws IOException {

        int    userId = Integer.parseInt(request.getParameter("userId"));
        int    points = Integer.parseInt(request.getParameter("points"));
        String desc   = request.getParameter("description");

        userPointsDao.addPoints(userId, points,
                desc != null ? desc : "Points added by Admin", 0);
        response.sendRedirect(request.getContextPath()
                + "/admin/users?action=detail&id=" + userId);
    }
}