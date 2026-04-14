package com.neospark.neohub.controller.auth;

import com.neospark.neohub.dao.UserDao;
import com.neospark.neohub.dao.UserDaoImpl;
import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.CookieUtil;
import com.neospark.neohub.utils.PasswordUtil;
import com.neospark.neohub.utils.SessionUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserDao userDao;

    @Override
    public void init() throws ServletException {
        userDao = new UserDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // If already logged in, redirect appropriately
        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");
        if (loggedInUser != null) {
            if (loggedInUser.isAdmin()) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/home");
            }
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/common/login.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email    = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Email and password are required");
            request.getRequestDispatcher("/WEB-INF/views/common/login.jsp")
                   .forward(request, response);
            return;
        }

        User user = userDao.findUserByEmail(email.trim());

        if (user == null || !PasswordUtil.checkPassword(password, user.getPassword())) {
            request.setAttribute("error", "Invalid email or password");
            request.getRequestDispatcher("/WEB-INF/views/common/login.jsp")
                   .forward(request, response);
            return;
        }

        if (!user.isActive()) {
            request.setAttribute("error",
                    "Your account has been deactivated. Contact support.");
            request.getRequestDispatcher("/WEB-INF/views/common/login.jsp")
                   .forward(request, response);
            return;
        }

        // Set session with full user object
        SessionUtil.setAttribute(request, "loggedInUser", user);
        // Set cookie with username
        CookieUtil.addCookie(response, "username",
                user.getFullName(), 7 * 24 * 60 * 60);

        // Role-based redirect
        if (user.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
        } else {
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }
}