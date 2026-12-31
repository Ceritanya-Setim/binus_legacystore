package com.binus.legacystore.models;

import java.math.BigDecimal;

public class AccountStats {
  private BigDecimal totalSpent = BigDecimal.ZERO;
  private int yearJoined;
  private boolean isActive;

  public AccountStats(int yearJoined) {
    this.yearJoined = yearJoined;
    this.isActive = true;
  }

  public void addSpent(BigDecimal amount) {
    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Amount must at not null and more than zero");
    }
    this.totalSpent.add(amount);
  }

  public void subtractSpent(BigDecimal amount) {
    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Amount must at not null and more than zero");
    }
    this.totalSpent.subtract(amount);
  }

  public void setActive(boolean isActive) {
    this.isActive = isActive;
  }

  public BigDecimal getTotalSpent() {
    return this.totalSpent;
  }

  public int getYearJoined() {
    return this.yearJoined;
  }

  public boolean isActive() {
    return this.isActive;
  }
}
