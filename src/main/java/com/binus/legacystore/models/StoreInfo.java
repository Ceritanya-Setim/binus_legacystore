package com.binus.legacystore.models;

public record StoreInfo(
    String name,
    String street,
    String cityPostal,
    String phone,
    String taxId) {
  public static final StoreInfo DEFAULT = new StoreInfo(
      "LEGACY STORE",
      "Jl. Kemanggisan Ilir III No. 45",
      "Jakarta Barat 11480",
      "(021) 1234-5678",
      "01.234.567.8-901.000");
}