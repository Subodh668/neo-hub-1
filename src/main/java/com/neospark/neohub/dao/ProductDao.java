package com.neospark.neohub.dao;

import java.util.List;

import com.neospark.neohub.model.Product;

public interface ProductDao {
    // Create
    boolean addProduct(Product product);

    // Read
    Product getProductById(int id);
    List<Product> getAllProducts();
    List<Product> getActiveProducts();
    List<Product> getProductsByCategory(int categoryId);
    List<Product> searchProducts(String keyword);
    List<Product> filterProducts(int categoryId, double minPrice,
                                  double maxPrice, String sortBy);
    List<Product> getFeaturedProducts(int limit);
    List<Product> getLowStockProducts(int threshold);

    // Update
    boolean updateProduct(Product product);
    boolean updateProductImage(int productId, String imagePath);
    boolean updateStock(int productId, int quantity);
    boolean toggleStatus(int productId, boolean isActive);

    // Delete
    boolean deleteProduct(int productId);

    // Count
    int getTotalProducts();
}