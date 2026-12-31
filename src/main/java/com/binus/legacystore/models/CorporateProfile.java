package com.binus.legacystore.models;

public class CorporateProfile {
  private String taxId;
  private String contactPerson;

  public CorporateProfile(String taxId, String contactPerson) {
    if (taxId == null || taxId.isBlank())
      throw new IllegalArgumentException("TaxId must not be empty");
    if (contactPerson == null || contactPerson.isBlank())
      throw new IllegalArgumentException("Contact person must not be empty");

    this.taxId = taxId;
    this.contactPerson = contactPerson;
  }

  public String getTaxId() {
    return this.taxId;
  }

}
