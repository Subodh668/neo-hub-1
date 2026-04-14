package com.neospark.neohub.filter;

import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.SessionUtil;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/admin/*")
public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest  request  = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");

        if (loggedInUser == null) {
            // Not logged in at all
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        if (!loggedInUser.isAdmin()) {
            // Logged in but not admin
            response.sendRedirect(request.getContextPath()
                    + "/WEB-INF/views/common/unauthorized.jsp");
            return;
        }

        // Is admin — allow through
        chain.doFilter(request, response);
    }

    @Override public void init(FilterConfig filterConfig) {}
    @Override public void destroy() {}
}