package com.neospark.neohub.controller.user;

import com.neospark.neohub.dao.*;
import com.neospark.neohub.model.Cart;
import com.neospark.neohub.model.Product;
import com.neospark.neohub.model.User;
import com.neospark.neohub.utils.SessionUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/user/cart")
public class CartServlet extends HttpServlet {

    private CartDao    cartDao;
    private ProductDao productDao;

    @Override
    public void init() throws ServletException {
        cartDao    = new CartDaoImpl();
        productDao = new ProductDaoImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");
        Cart cart = getOrCreateCart(loggedInUser.getId());

        request.setAttribute("cart", cart);
        request.getRequestDispatcher("/WEB-INF/views/user/cart.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        User loggedInUser = (User) SessionUtil.getAttribute(request, "loggedInUser");

        switch (action != null ? action : "") {
            case "add":
                handleAddToCart(request, response, loggedInUser);
                break;
            case "update":
                handleUpdateCart(request, response, loggedInUser);
                break;
            case "remove":
                handleRemoveItem(request, response, loggedInUser);
                break;
            case "clear":
                cartDao.clearCart(loggedInUser.getId());
                response.sendRedirect(request.getContextPath() + "/user/cart");
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/user/cart");
        }
    }

    private void handleAddToCart(HttpServletRequest request,
                                  HttpServletResponse response, User loggedInUser)
            throws IOException, ServletException {

        int productId = Integer.parseInt(request.getParameter("productId"));
        int quantity  = Integer.parseInt(request.getParameter("quantity") != null
                      ? request.getParameter("quantity") : "1");

        Product product = productDao.getProductById(productId);

        if (product == null || !product.isActive()) {
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        if (quantity > product.getStock()) {
            request.setAttribute("error", "Not enough stock available");
            request.setAttribute("product", product);
            request.getRequestDispatcher("/WEB-INF/views/user/productDetail.jsp")
                   .forward(request, response);
            return;
        }

        Cart cart   = getOrCreateCart(loggedInUser.getId());
        boolean ok  = cartDao.addItem(cart.getId(), productId, quantity);

        if (ok) {
            response.sendRedirect(request.getContextPath() + "/user/cart");
        } else {
            response.sendRedirect(request.getContextPath() + "/products?action=detail&id=" + productId);
        }
    }

    private void handleUpdateCart(HttpServletRequest request,
                                   HttpServletResponse response, User loggedInUser)
            throws IOException {

        int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
        int quantity   = Integer.parseInt(request.getParameter("quantity"));

        if (quantity <= 0) {
            cartDao.removeItem(cartItemId);
        } else {
            cartDao.updateItemQuantity(cartItemId, quantity);
        }
        response.sendRedirect(request.getContextPath() + "/user/cart");
    }

    private void handleRemoveItem(HttpServletRequest request,
                                   HttpServletResponse response, User loggedInUser)
            throws IOException {

        int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
        cartDao.removeItem(cartItemId);
        response.sendRedirect(request.getContextPath() + "/user/cart");
    }

    private Cart getOrCreateCart(int userId) {
        Cart cart = cartDao.getCartByUserId(userId);
        if (cart == null) {
            int cartId = cartDao.createCart(userId);
            cart = cartDao.getCartByUserId(userId);
        }
        return cart;
    }
}