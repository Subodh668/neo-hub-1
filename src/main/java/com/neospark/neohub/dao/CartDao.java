package com.neospark.neohub.dao;

import java.util.List;

import com.neospark.neohub.model.Cart;
import com.neospark.neohub.model.CartItem;

public interface CartDao {
    // Cart Operations
    Cart getCartByUserId(int userId);
    int createCart(int userId);

    // Cart Item Operations
    boolean addItem(int cartId, int productId, int quantity);
    boolean updateItemQuantity(int cartItemId, int quantity);
    boolean removeItem(int cartItemId);
    boolean clearCart(int userId);

    // Helpers
    CartItem getCartItem(int cartId, int productId);
    List<CartItem> getCartItems(int cartId);
    int getCartItemCount(int userId);
}