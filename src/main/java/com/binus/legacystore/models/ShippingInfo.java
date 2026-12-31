package com.binus.legacystore.models;

import java.time.Instant;

public class ShippingInfo {
  private String trackingNumber;
  private Instant shippedDate;
  private Instant deliveredDate;

  public ShippingInfo(String trackingNumber, Instant deliveredDate) {
    if (trackingNumber == null || trackingNumber.isBlank()) {
      throw new IllegalArgumentException("Tracking number must not be null");
    }

    this.shippedDate = Instant.now();
    this.trackingNumber = trackingNumber.trim();

    if (deliveredDate != null && deliveredDate.isBefore(shippedDate)) {
      throw new IllegalArgumentException("Delivered date must not before shipped date.");
    }

    this.deliveredDate = deliveredDate;
  }

  public String getTrackingNumber() {
    return this.trackingNumber;
  }
}
