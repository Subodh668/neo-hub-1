package com.neospark.neohub.filter;

import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.SessionUtil;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/user/*")
public class UserFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest  request  = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");

        if (loggedInUser == null) {
            // Save attempted URL to redirect back after login
            String attemptedUrl = request.getRequestURI();
            request.getSession().setAttribute("redirectAfterLogin", attemptedUrl);
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        if (loggedInUser.isAdmin()) {
            // Admin should use admin panel
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override public void init(FilterConfig filterConfig) {}
    @Override public void destroy() {}
}