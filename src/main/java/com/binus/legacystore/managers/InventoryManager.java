package com.binus.legacystore.managers;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.binus.legacystore.models.Product;

public class InventoryManager {

  private final List<Product> products;

  public InventoryManager(List<Product> products) {
    Objects.requireNonNull(products, "Product must not be null");
    this.products = new ArrayList<>(products);
  }

  public void addProduct(Product product) {
    if (product == null)
      throw new IllegalArgumentException("Product must not be null");
    products.add(product);
  }

  public Product findById(int productId) {
    for (Product product : products) {
      if (product.getId() == productId) {
        return product;
      }
    }
    return null;
  }

  public boolean isInStock(int productId, int quantity) {
    Product product = findById(productId);
    return product != null && product.hasStock(quantity);
  }

  public void reduceStock(int productId, int quantity) {
    Product product = findById(productId);
    if (product != null) {
      product.decreaseStock(quantity);
    }
  }

  public void restoreStock(int productId, int quantity) {
    Product product = findById(productId);
    if (product != null) {
      product.restock(quantity);
    }
  }

  public int getStockLevel(int productId) {
    Product product = findById(productId);
    return product == null ? 0 : product.getStockQuantity();
  }

  public List<Product> getAllProducts() {
    return List.copyOf(products);
  }
}