package com.binus.legacystore.dtos;

import java.math.BigDecimal;
import java.util.Objects;

import com.binus.legacystore.contracts.ShippingMethod;

public record ShippingRequest(
    ShippingMethod method,
    double weight,
    String originCity,
    String destCity,
    String destCountry,
    boolean expedited,
    boolean insurance,
    BigDecimal declaredValue) {
  public ShippingRequest {
    declaredValue = Objects.requireNonNullElse(declaredValue, BigDecimal.ZERO);
  }
}
