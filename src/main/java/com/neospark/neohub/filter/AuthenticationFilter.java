package com.neospark.neohub.filter;

import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.SessionUtil;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    // Paths that don't need login
    private static final String[] PUBLIC_PATHS = {
        "/login", "/register", "/products",
        "/static/", "/index.jsp",
        "/error/", "/about", "/contact"
    };

    @Override
    public void doFilter(ServletRequest req, ServletResponse res,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest  request  = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String path = request.getServletPath();

        // Allow public paths through
        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");

        // Not logged in
        if (loggedInUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Logged in user trying to access admin area
        if (path.startsWith("/admin") && !loggedInUser.isAdmin()) {
            response.sendRedirect(request.getContextPath()
                    + "/WEB-INF/views/common/unauthorized.jsp");
            return;
        }

        // Admin trying to access user area (optional guard)
        if (path.startsWith("/user") && loggedInUser.isAdmin()) {
            response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            return;
        }

        chain.doFilter(request, response);
    }

    private boolean isPublicPath(String path) {
        for (String publicPath : PUBLIC_PATHS) {
            if (path.startsWith(publicPath) || path.equals(publicPath)) {
                return true;
            }
        }
        return false;
    }

    @Override public void init(FilterConfig filterConfig) {}
    @Override public void destroy() {}
}