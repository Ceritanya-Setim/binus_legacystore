package com.binus.legacystore.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

import com.binus.legacystore.contracts.CustomerType;
import com.binus.legacystore.models.Address;
import com.binus.legacystore.models.CorporateProfile;
import com.binus.legacystore.models.Customer;
import com.binus.legacystore.models.GiftDetail;
import com.binus.legacystore.models.Order;
import com.binus.legacystore.models.OrderItem;
import com.binus.legacystore.models.StoreInfo;

public class Invoice {

  private static final int ITEM_NAME_COL_WIDTH = 30;
  private static final int MAX_ITEM_NAME_LENGTH = 28;
  private static final int QTY_COL_WIDTH = 5;
  private static final int PRICE_COL_WIDTH = 12;
  private static final int AMOUNT_LABEL_WIDTH = 49;

  private static final String DOUBLE_LINE = "====================================================";
  private static final String SINGLE_LINE = "----------------------------------------------------";
  private static final String INVOICE_TITLE = "                   INVOICE                          ";
  private static final String RECEIPT_TITLE = "                  RECEIPT                          ";
  private static final int DEFAULT_TAX_RATE_PERCENT = 11;

  private final StoreInfo storeInfo = StoreInfo.DEFAULT;

  public String generateInvoice(Order order, Customer customer) {
    Objects.requireNonNull(customer, "Customer must not be null");
    order = customer.getOrderById(order.getId());
    Objects.requireNonNull(customer, "Order id is not valid for this customer");

    StringBuilder sb = new StringBuilder();
    appendHeader(sb, INVOICE_TITLE, true);
    sb.append("Invoice #: INV-").append(order.getId()).append("\n");
    sb.append("Date: ").append(order.getDate()).append("\n\n");
    appendBillTo(sb, customer);
    sb.append("\n");
    appendShippingAddress(sb, customer.getAddress());
    sb.append(SINGLE_LINE).append("\n");
    appendCustomerTierBadge(sb, customer);
    sb.append("\n");
    appendItemsTable(sb, order.getOrderItems());
    appendTotals(sb, order);
    appendOrderMeta(sb, order);
    appendGiftSection(sb, order.getGiftDetail());
    sb.append("\nThank you for your business!\n");
    sb.append(DOUBLE_LINE).append("\n");
    return sb.toString();
  }

  public String generateReceipt(Order order, Customer customer) {
    Objects.requireNonNull(customer, "Customer must not be null");
    order = customer.getOrderById(order.getId());
    Objects.requireNonNull(customer, "Order id is not valid for this customer");

    StringBuilder sb = new StringBuilder();
    appendHeader(sb, RECEIPT_TITLE, false);
    sb.append("Receipt #: RCP-").append(order.getId()).append("\n");
    sb.append("Date: ").append(order.getDate()).append("\n");
    sb.append("Customer: ").append(customer.getName()).append("\n");
    sb.append(SINGLE_LINE).append("\n");
    appendReceiptItems(sb, order.getOrderItems());
    sb.append(SINGLE_LINE).append("\n");
    sb.append("TOTAL: ").append(formatMoney(order.getTotal())).append("\n");
    sb.append("Payment: ").append(order.getPaymentType()).append("\n");
    sb.append(DOUBLE_LINE).append("\n");
    sb.append("Thank you!\n");
    return sb.toString();
  }

  private void appendHeader(StringBuilder sb, String titleLine, boolean includeContact) {
    sb.append(DOUBLE_LINE).append("\n");
    sb.append("                ").append(storeInfo.name()).append("                       \n");
    sb.append("         ").append(storeInfo.street()).append("            \n");
    sb.append("              ").append(storeInfo.cityPostal()).append("                   \n");
    if (includeContact) {
      sb.append("           Phone: ").append(storeInfo.phone()).append("                   \n");
      sb.append("           NPWP: ").append(storeInfo.taxId()).append("               \n");
    }
    sb.append(DOUBLE_LINE).append("\n");
    sb.append(titleLine).append("\n");
    sb.append(DOUBLE_LINE).append("\n");
  }

  private void appendBillTo(StringBuilder sb, Customer customer) {
    sb.append("Bill To:\n")
        .append("  ").append(customer.getName()).append("\n")
        .append("  ").append(customer.getEmail()).append("\n")
        .append("  ").append(customer.getPhoneNumber()).append("\n");
  }

  private void appendShippingAddress(StringBuilder sb, Address address) {
    if (address == null) {
      return;
    }
    sb.append("Shipping Address:\n")
        .append("  ").append(address.getStreet()).append("\n")
        .append("  ").append(address.getCity()).append(", ").append(address.getPostalCode()).append("\n")
        .append("  ").append(address.getCountry()).append("\n");
  }

  private void appendCustomerTierBadge(StringBuilder sb, Customer customer) {
    CustomerType customerType = customer.getCustomerType();
    if (customerType != null) {
      sb.append(customerType.getBadgeForInvoice());
      if (!customerType.getBadgeForInvoice().endsWith("\n")) {
        sb.append("\n");
      }
    }

    if (customerType.getName().equals("CORPORATE")) {
      CorporateProfile profile = customer.getCorporateProfile();
      sb.append("Tax ID: ").append(profile.getTaxId()).append("\n");
    }
  }

  private void appendItemsTable(StringBuilder sb, List<OrderItem> items) {
    String headerFormat = "%-" + ITEM_NAME_COL_WIDTH + "s %"
        + QTY_COL_WIDTH + "s %"
        + PRICE_COL_WIDTH + "s %"
        + PRICE_COL_WIDTH + "s\n";
    String rowFormat = "%-" + ITEM_NAME_COL_WIDTH + "s %"
        + QTY_COL_WIDTH + "d %"
        + PRICE_COL_WIDTH + ".2f %"
        + PRICE_COL_WIDTH + ".2f\n";

    sb.append(String.format(headerFormat, "Item", "Qty", "Unit Price", "Subtotal"));
    sb.append(SINGLE_LINE).append("\n");
    for (OrderItem item : items) {
      sb.append(String.format(
          rowFormat,
          truncate(item.getProductName(), MAX_ITEM_NAME_LENGTH),
          item.getQuantity(),
          item.getUnitPrice(),
          item.getSubtotal()));
    }
    sb.append(SINGLE_LINE).append("\n");
  }

  private void appendReceiptItems(StringBuilder sb, List<OrderItem> items) {
    for (OrderItem item : items) {
      sb.append(item.getProductName())
          .append(" x").append(item.getQuantity())
          .append(" = ").append(formatMoney(item.getSubtotal()))
          .append("\n");
    }
  }

  private void appendTotals(StringBuilder sb, Order order) {
    appendAmountLine(sb, "Subtotal:", order.getSubtotal());
    BigDecimal discount = order.getDiscount();
    if (discount.compareTo(BigDecimal.ZERO) > 0) {
      appendAmountLine(sb, "Discount:", discount.negate());
    }
    appendAmountLine(sb, "Shipping:", order.getShipping());
    String taxLabel = "Tax (" + DEFAULT_TAX_RATE_PERCENT + "%):";
    appendAmountLine(sb, taxLabel, order.getTax());
    sb.append(DOUBLE_LINE).append("\n");
    appendAmountLine(sb, "TOTAL (IDR):", order.getTotal());
    sb.append(DOUBLE_LINE).append("\n");
  }

  private void appendAmountLine(StringBuilder sb, String label, BigDecimal amount) {
    String format = "%-" + AMOUNT_LABEL_WIDTH + "s %" + PRICE_COL_WIDTH + ".2f\n";
    sb.append(String.format(format, label, amount));
  }

  private void appendOrderMeta(StringBuilder sb, Order order) {
    sb.append("Payment Method: ").append(order.getPaymentType()).append("\n")
        .append("Shipping Method: ").append(order.getShippingMethod()).append("\n")
        .append("Status: ").append(order.getStatus()).append("\n");
  }

  private void appendGiftSection(StringBuilder sb, GiftDetail giftDetails) {
    if (giftDetails == null) {
      return;
    }
    sb.append("\n*** GIFT ORDER ***\n")
        .append("Gift Message: ").append(giftDetails.message()).append("\n");
  }

  private static String truncate(String value, int maxLength) {
    String safe = Objects.requireNonNullElse(value, "");
    return safe.length() > maxLength ? safe.substring(0, maxLength) : safe;
  }

  private static String formatMoney(BigDecimal amount) {
    return "Rp " + amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
  }
}