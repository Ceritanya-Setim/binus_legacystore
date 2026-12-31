package com.binus.legacystore.models;

import java.math.BigDecimal;
import java.util.Objects;

import com.binus.legacystore.enums.ProductCategory;

public class Product {
  private final int id;
  private final String name;
  private String description;
  private final ProductCategory category;
  private Supplier supplier;
  private final ProductPricing pricing;
  private final ProductInventory inventory;
  private boolean featured;

  public Product(int id, String name, BigDecimal price, ProductCategory category, double weight, int stockQuantity) {
    if (id < 0) {
      throw new IllegalArgumentException("Id must be greater than or equal to 0");
    }
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name must not be empty");
    }
    if (category == null) {
      throw new IllegalArgumentException("Category must not be null");
    }

    this.id = id;
    this.name = name.trim();
    this.description = "";
    this.category = category;
    this.pricing = new ProductPricing(price);
    this.inventory = new ProductInventory(weight, stockQuantity);
    this.featured = false;
  }

  public boolean isAvailable() {
    return this.inventory.isAvailable();
  }

  public boolean hasStock(int quantity) {
    return this.inventory.hasStock(quantity);
  }

  public void decreaseStock(int quantity) {
    this.inventory.decreaseStock(quantity);
  }

  public void restock(int quantity) {
    this.inventory.restock(quantity);
  }

  public void setDescription(String description) {
    this.description = Objects.requireNonNullElse(description, "").trim();
  }

  public void setSupplier(Supplier supplier) {
    this.supplier = supplier;
  }

  public void setFeatured(boolean featured) {
    this.featured = featured;
  }

  public int getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }

  public String getDescription() {
    return this.description;
  }

  public ProductCategory getCategory() {
    return this.category;
  }

  public String getCategoryLabel() {
    return this.category.getLabel();
  }

  public Supplier getSupplier() {
    return this.supplier;
  }

  public ProductPricing getPricing() {
    return this.pricing;
  }

  public ProductInventory getInventory() {
    return this.inventory;
  }

  public boolean isFeatured() {
    return this.featured;
  }

  public BigDecimal getPrice() {
    return this.pricing.getPrice();
  }

  public double getWeight() {
    return this.inventory.getWeight();
  }

  public int getStockQuantity() {
    return this.inventory.getStockQuantity();
  }
}
