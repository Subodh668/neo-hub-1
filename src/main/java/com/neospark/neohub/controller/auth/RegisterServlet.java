package com.neospark.neohub.controller.auth;

import com.neospark.neohub.dao.UserDao;
import com.neospark.neohub.dao.UserDaoImpl;
import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.PasswordUtil;
import com.neospark.neohub.utils.SessionUtil;
import com.neospark.neohub.utils.ValidationUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserDao userDao;

    @Override
    public void init() throws ServletException {
        userDao = new UserDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");
        if (loggedInUser != null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/user/registration.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullName        = request.getParameter("fullName");
        String email           = request.getParameter("email");
        String password        = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String phone           = request.getParameter("phone");

        // Validation
        if (ValidationUtil.isEmpty(fullName) || ValidationUtil.isEmpty(email)
                || ValidationUtil.isEmpty(password)) {
            request.setAttribute("error", "Full name, email and password are required");
            request.getRequestDispatcher("/WEB-INF/views/user/registration.jsp")
                   .forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match");
            request.getRequestDispatcher("/WEB-INF/views/user/registration.jsp")
                   .forward(request, response);
            return;
        }

        if (password.length() < 6) {
            request.setAttribute("error", "Password must be at least 6 characters");
            request.getRequestDispatcher("/WEB-INF/views/user/registration.jsp")
                   .forward(request, response);
            return;
        }

        if (!ValidationUtil.isValidEmail(email)) {
            request.setAttribute("error", "Please enter a valid email address");
            request.getRequestDispatcher("/WEB-INF/views/user/registration.jsp")
                   .forward(request, response);
            return;
        }

        if (userDao.emailExists(email.trim())) {
            request.setAttribute("error",
                    "An account with this email already exists");
            request.getRequestDispatcher("/WEB-INF/views/user/registration.jsp")
                   .forward(request, response);
            return;
        }

        User user = new User();
        user.setFullName(fullName.trim());
        user.setEmail(email.trim().toLowerCase());
        user.setPassword(PasswordUtil.getHashPassword(password));
        user.setPhone(phone);
        user.setRole("USER");

        if (userDao.registerUser(user)) {
            request.setAttribute("success",
                    "Account created successfully! Please login.");
            request.getRequestDispatcher("/WEB-INF/views/common/login.jsp")
                   .forward(request, response);
        } else {
            request.setAttribute("error",
                    "Registration failed. Please try again.");
            request.getRequestDispatcher("/WEB-INF/views/user/registration.jsp")
                   .forward(request, response);
        }
    }
}