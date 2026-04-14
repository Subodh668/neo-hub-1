package com.neospark.neohub.controller.user;

import com.neospark.neohub.dao.UserDao;
import com.neospark.neohub.dao.UserDaoImpl;
import com.neospark.neohub.dao.UserPointsDao;
import com.neospark.neohub.dao.UserPointsDaoImpl;
import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.PasswordUtil;
import com.neospark.neohub.utils.SessionUtil;
import com.neospark.neohub.utils.ValidationUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@WebServlet("/user/profile")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024) // 5MB
public class ProfileServlet extends HttpServlet {

    private UserDao userDao;
    private UserPointsDao userPointsDao;

    @Override
    public void init() throws ServletException {
        userDao       = new UserDaoImpl();
        userPointsDao = new UserPointsDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");
        // Refresh user from DB for latest data
        User user = userDao.findUserById(loggedInUser.getId());
        int points = userPointsDao.getPointsBalance(user.getId());

        request.setAttribute("user", user);
        request.setAttribute("points", points);
        request.getRequestDispatcher("/WEB-INF/views/user/profile.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");

        switch (action != null ? action : "") {
            case "updateProfile":
                handleUpdateProfile(request, response, loggedInUser);
                break;
            case "changePassword":
                handleChangePassword(request, response, loggedInUser);
                break;
            case "uploadPhoto":
                handleUploadPhoto(request, response, loggedInUser);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/user/profile");
        }
    }

    private void handleUpdateProfile(HttpServletRequest request,
                                     HttpServletResponse response, User loggedInUser)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String phone    = request.getParameter("phone");
        String province = request.getParameter("province");
        String district = request.getParameter("district");
        String city     = request.getParameter("city");
        String ward     = request.getParameter("ward");
        String street   = request.getParameter("street");
        String landmark = request.getParameter("landmark");

        if (ValidationUtil.isEmpty(fullName)) {
            request.setAttribute("error", "Full name is required");
            doGet(request, response);
            return;
        }

        User user = userDao.findUserById(loggedInUser.getId());
        user.setFullName(fullName);
        user.setPhone(phone);
        user.setProvince(province);
        user.setDistrict(district);
        user.setCity(city);
        user.setWard(ward);
        user.setStreet(street);
        user.setLandmark(landmark);

        if (userDao.updateProfile(user)) {
            // Update session with new data
            SessionUtil.setAttribute(request, "loggedInUser", user);
            request.setAttribute("success", "Profile updated successfully!");
        } else {
            request.setAttribute("error", "Failed to update profile. Try again.");
        }
        doGet(request, response);
    }

    private void handleChangePassword(HttpServletRequest request,
                                      HttpServletResponse response, User loggedInUser)
            throws ServletException, IOException {

        String currentPassword = request.getParameter("currentPassword");
        String newPassword     = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        User user = userDao.findUserById(loggedInUser.getId());

        if (!PasswordUtil.checkPassword(currentPassword, user.getPassword())) {
            request.setAttribute("error", "Current password is incorrect");
            doGet(request, response);
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            request.setAttribute("error", "New passwords do not match");
            doGet(request, response);
            return;
        }

        if (newPassword.length() < 6) {
            request.setAttribute("error", "Password must be at least 6 characters");
            doGet(request, response);
            return;
        }

        String hashed = PasswordUtil.getHashPassword(newPassword);
        if (userDao.updatePassword(loggedInUser.getId(), hashed)) {
            request.setAttribute("success", "Password changed successfully!");
        } else {
            request.setAttribute("error", "Failed to change password. Try again.");
        }
        doGet(request, response);
    }

    private void handleUploadPhoto(HttpServletRequest request,
                                   HttpServletResponse response, User loggedInUser)
            throws ServletException, IOException {

        Part filePart = request.getPart("profilePhoto");

        if (filePart == null || filePart.getSize() == 0) {
            request.setAttribute("error", "Please select a photo to upload");
            doGet(request, response);
            return;
        }

        String fileName    = filePart.getSubmittedFileName();
        String extension   = fileName.substring(fileName.lastIndexOf("."));
        String newFileName = "profile_" + loggedInUser.getId() + "_"
                           + UUID.randomUUID() + extension;

        String uploadDir = getServletContext().getRealPath("/static/uploads/profiles/");
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        filePart.write(uploadDir + File.separator + newFileName);

        if (userDao.updateProfileImage(loggedInUser.getId(), newFileName)) {
            User updatedUser = userDao.findUserById(loggedInUser.getId());
            SessionUtil.setAttribute(request, "loggedInUser", updatedUser);
            request.setAttribute("success", "Profile photo updated!");
        } else {
            request.setAttribute("error", "Failed to upload photo. Try again.");
        }
        doGet(request, response);
    }
}