package com.binus.legacystore.models;

import java.math.BigDecimal;

public class OrderItem {
  private Product product;
  private String productName;
  private int quantity;
  private BigDecimal unitPrice;
  private String notes;

  public OrderItem(Product product, int quantity) {
    if (product == null)
      throw new IllegalArgumentException("Product must not null");
    if (quantity <= 0)
      throw new IllegalArgumentException("Quantity must not be negative or zero");

    this.product = product;
    this.productName = product.getName();
    this.quantity = quantity;
    this.unitPrice = product.getPrice();
  }

  public Product getProduct() {
    return this.product;
  }

  public String getProductName() {
    return this.productName;
  }

  public int getQuantity() {
    return this.quantity;
  }

  public BigDecimal getUnitPrice() {
    return this.unitPrice;
  }

  public BigDecimal getSubtotal() {
    return this.unitPrice.multiply(BigDecimal.valueOf(this.quantity));
  }
}
