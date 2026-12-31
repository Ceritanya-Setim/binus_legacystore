package com.binus.legacystore.models;

import java.util.Objects;

public record GiftDetail(String wrapType, String message) {
  public GiftDetail {
    if (wrapType == null || wrapType.isBlank()) {
      throw new IllegalArgumentException("Wrap Type must not be null");
    }
    wrapType = wrapType.trim();
    message = Objects.requireNonNullElse(message, "").trim();
  }
}
