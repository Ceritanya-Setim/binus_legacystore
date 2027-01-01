package com.binus.legacystore.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

import com.binus.legacystore.contracts.CustomerType;
import com.binus.legacystore.models.Address;
import com.binus.legacystore.models.Customer;
import com.binus.legacystore.models.GiftDetail;
import com.binus.legacystore.models.Order;
import com.binus.legacystore.models.OrderItem;
import com.binus.legacystore.models.ShippingInfo;

public class EmailService {

  private String smtpHost = "smtp.legacystore.com";
  private int smtpPort = 587;
  private String fromAddress = "noreply@legacystore.com";
  private final String STORE_SIGNATURE = "Legacy Store Team";
  private static final String MEMBER_DISCOUNT_LABEL = "5%";

  private void sendEmail(String to, String subject, String body) {
    System.out.println("[EMAIL] Connecting to " + smtpHost + ":" + smtpPort);
    System.out.println("[EMAIL] From: " + fromAddress);
    System.out.println("[EMAIL] To: " + to);
    System.out.println("[EMAIL] Subject: " + subject);
    System.out.println("[EMAIL] Body: " + body);
    System.out.println("[EMAIL] Sent.");
  }

  public void sendOrderConfirmation(Customer customer, Order order) {
    Objects.requireNonNull(customer, "Customer must not be null");
    order = customer.getOrderById(order.getId());
    Objects.requireNonNull(customer, "Order id is not valid for this customer");

    String subject = "Order Confirmation #" + order.getId();
    String body = buildOrderConfirmationBody(customer, order);

    sendEmail(customer.getEmail(), subject, body);
  }

  private String buildOrderConfirmationBody(Customer customer, Order order) {
    StringBuilder body = startOrderEmail(customer, order, "Thank you for your order!");
    body.append("Date: ").append(order.getDate()).append("\n");

    appendCustomerTierMessage(body, customer.getCustomerType());
    appendItemsSection(body, order.getOrderItems());
    appendTotalsSection(body, order);

    body.append("Payment Method: ").append(order.getPaymentType().getName()).append("\n");
    body.append("Shipping Method: ").append(order.getShippingMethod().getName()).append("\n");

    appendShippingAddress(body, customer.getAddress());
    appendGiftMessage(body, order.getGiftDetail());
    appendFooter(body);

    return body.toString();
  }

  public void sendShipmentNotification(Customer customer, Order order) {
    Objects.requireNonNull(customer, "Customer must not be null");
    order = customer.getOrderById(order.getId());
    Objects.requireNonNull(customer, "Order id is not valid for this customer");

    ShippingInfo shipment = order.getShippingInfo();
    if (shipment == null) {
      throw new IllegalStateException("Cannot send shippment notification because of invalid Shipment Info");
    }

    String subject = "Your Order #" + order.getId() + " Has Shipped";
    String body = buildShipmentNotificationBody(customer, order, shipment);
    sendEmail(customer.getEmail(), subject, body);
  }

  private String buildShipmentNotificationBody(Customer customer, Order order, ShippingInfo shipment) {
    StringBuilder body = startOrderEmail(customer, order, "Your order has shipped!");
    body.append("Tracking Number: ").append(shipment.getTrackingNumber()).append("\n");
    body.append("Shipping Method: ").append(order.getShippingMethod()).append("\n\n");
    appendFooter(body);
    return body.toString();
  }

  private void appendCustomerTierMessage(StringBuilder body, CustomerType customerType) {
    switch (customerType.getName()) {
      case "VIP" -> body.append("VIP Customer - Thank you for your loyalty!\n");
      case "MEMBER" ->
        body.append("Member Customer - Enjoy your ").append(MEMBER_DISCOUNT_LABEL).append(" discount!\n");
    }
  }

  private void appendItemsSection(StringBuilder body, List<OrderItem> items) {
    body.append("\nItems:\n");
    for (OrderItem item : items) {
      body.append("  - ").append(item.getProductName())
          .append(" x ").append(item.getQuantity())
          .append(" @ ").append(formatMoney(item.getUnitPrice()))
          .append(" = ").append(formatMoney(item.getSubtotal()));
    }
    body.append("\n");
  }

  private void appendTotalsSection(StringBuilder body, Order order) {
    body.append("\n")
        .append("Subtotal: ").append(formatMoney(order.getSubtotal())).append("\n")
        .append("Discount: ").append(formatMoney(order.getDiscount())).append("\n")
        .append("Shipping: ").append(formatMoney(order.getShipping())).append("\n")
        .append("Tax: ").append(formatMoney(order.getTax())).append("\n")
        .append("TOTAL: ").append(formatMoney(order.getTotal())).append("\n\n");
  }

  public StringBuilder startOrderEmail(Customer customer, Order order, String intro) {
    return new StringBuilder().append("Dear ")
        .append(customer.getName()).append(",\n\n")
        .append(intro).append("\n\n")
        .append("Order #: ").append(order.getId()).append("\n");
  }

  private void appendShippingAddress(StringBuilder body, Address address) {
    if (address == null) {
      return;
    }
    body.append("Shipping To:\n")
        .append("  ").append(address.getStreet()).append("\n")
        .append("  ").append(address.getCity()).append(", ").append(address.getPostalCode()).append("\n")
        .append("  ").append(address.getCountry()).append("\n");
  }

  private void appendGiftMessage(StringBuilder body, GiftDetail giftDetail) {
    if (giftDetail != null) {
      body.append("\nGift Message: ").append(giftDetail.message()).append("\n");
    }
  }

  private void appendFooter(StringBuilder body) {
    body.append("\nBest regards,\n").append(STORE_SIGNATURE);
  }

  private String formatMoney(BigDecimal amount) {
    return "Rp " + amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
  }
}