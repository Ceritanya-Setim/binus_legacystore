package com.binus.legacystore.models;

import java.math.BigDecimal;

import com.binus.legacystore.enums.ProductCategory;

public class Product {
  public final int id;
  public final String name;
  public String description;
  public final ProductCategory category;
  public Supplier supplier;
  public final ProductPricing pricing;
  public final ProductInventory inventory;
  public boolean featured;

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

  public String getCategoryLabel() {
    return this.category.getLabel();
  }
}
