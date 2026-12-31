package com.binus.legacystore.models;

public class ProductInventory {
  private int stockQuantity;
  private double weight;
  private boolean isAvailable;
  private String warehouseLocation;

  public ProductInventory(double weight, int stockQuantity) {
    if (weight <= 0) {
      throw new IllegalArgumentException("Weight must be greater than 0");
    }
    if (stockQuantity < 0) {
      throw new IllegalArgumentException("Stock quantity must not be negative");
    }
    this.weight = weight;
    this.stockQuantity = stockQuantity;
    this.isAvailable = true;
  }

  public void addQuantity(int quantity) {
    if (quantity < 0) {
      throw new IllegalArgumentException("Cannot add negative number");
    }
    this.stockQuantity += quantity;
  }

  public boolean hasStock(int quantity) {
    return stockQuantity >= quantity;
  }

  public void decreaseStock(int quantity) {
    if (!hasStock(quantity) || quantity <= 0) {
      throw new IllegalArgumentException("Quantity to decrease must not zero or below");
    }
    this.stockQuantity -= quantity;
  }

  public void restock(int quantity) {
    if (quantity <= 0) {
      throw new IllegalArgumentException("Quantity to increase must not zero or below");
    }
    this.stockQuantity -= quantity;
  }

  public int getStockQuantity() {
    return this.stockQuantity;
  }

  public double getWeight() {
    return this.weight;
  }

  public boolean isAvailable() {
    return this.isAvailable;
  }

  public String getWarehouseLocation() {
    return this.warehouseLocation;
  }
}
