package com.binus.legacystore.utils;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.binus.legacystore.contracts.ShippingMethod;
import com.binus.legacystore.dtos.ShippingRequest;
import com.binus.legacystore.factory.ShippingMethodFactory;
import com.binus.legacystore.models.Order;
import com.binus.legacystore.models.OrderItem;
import com.binus.legacystore.models.Product;

public class ShippingCalculator {

  private static final BigDecimal DEFAULT_RATE_PER_KG = BigDecimal.valueOf(5_000);
  private static final int DEFAULT_ESTIMATED_DAYS = 7;

  private static final String DOMESTIC_COUNTRY = "Indonesia";
  private static final BigDecimal INTERNATIONAL_MULTIPLIER = BigDecimal.valueOf(3);
  private static final BigDecimal SAME_CITY_MULTIPLIER = BigDecimal.valueOf(0.8);
  private static final BigDecimal EXPEDITED_MULTIPLIER = BigDecimal.valueOf(1.5);
  private static final BigDecimal INSURANCE_RATE = BigDecimal.valueOf(0.01);

  public BigDecimal calculateShipping(ShippingMethod method, double totalWeight) {
    if (method == null) {
      return DEFAULT_RATE_PER_KG.multiply(BigDecimal.valueOf(totalWeight));
    }
    return method.calculateShipping(totalWeight);
  }

  public BigDecimal calculateShipping(String method, double totalWeight) {
    return calculateShipping(ShippingMethodFactory.getShippingMethod(method), totalWeight);
  }

  public BigDecimal calculateShippingForOrder(Order order, List<Product> productCatalog) {
    Map<Integer, Double> weightByProductId = new HashMap<>();
    for (Product product : productCatalog) {
      weightByProductId.putIfAbsent(product.getId(), product.getWeight());
    }

    double totalWeight = 0;
    for (OrderItem item : order.getOrderItems()) {
      Double weight = weightByProductId.get(item.getProduct().getId());
      if (weight != null) {
        totalWeight += weight * item.getQuantity();
      }
    }
    return calculateShipping(order.getShippingMethod(), totalWeight);
  }

  public BigDecimal calculateShippingDetailed(ShippingRequest request) {
    BigDecimal base = calculateShipping(request.method(), request.weight());

    if (!DOMESTIC_COUNTRY.equalsIgnoreCase(request.destCountry())) {
      base = base.multiply(INTERNATIONAL_MULTIPLIER);
    }

    if (request.originCity() != null && request.originCity().equalsIgnoreCase(request.destCity())) {
      base = base.multiply(SAME_CITY_MULTIPLIER);
    }

    if (request.expedited()) {
      base = base.multiply(EXPEDITED_MULTIPLIER);
    }

    if (request.insurance()) {
      base = base.add(request.declaredValue().multiply(INSURANCE_RATE));
    }

    return base;
  }

  public int getEstimatedDeliveryDays(ShippingMethod method) {
    if (method == null) {
      return DEFAULT_ESTIMATED_DAYS;
    }
    return method.getEstimatedDeliveryDays();
  }

  public int getEstimatedDeliveryDays(String method) {
    return getEstimatedDeliveryDays(ShippingMethodFactory.getShippingMethod(method));
  }
}