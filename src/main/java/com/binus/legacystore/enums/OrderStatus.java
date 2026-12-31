package com.binus.legacystore.enums;

public enum OrderStatus {
  PENDING,
  PAID,
  NOT_PAID,
  CANCELLED,
  SHIPPED,
  DELIVERED;

  public boolean canCancel() {
    return this == PENDING || this == PAID || this == NOT_PAID;
  }
}
