package com.binus.legacystore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class InvoiceTest {
  private static Invoice invoice;
  private static OrderManager manager;
  private static Customer customer1;
  private static Customer customer2;
  private static Order order1;
  private static Order order2;

  @BeforeAll
  static void setup() {
    // Set same date for test data
    String dateString = "Wed Dec 23 22:04:40 WIB 2026";
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);
    ZonedDateTime zdt = ZonedDateTime.parse(dateString, formatter);
    Date fixDate = Date.from(zdt.toInstant());

    manager = new OrderManager();
    invoice = new Invoice();

    customer1 = new Customer(1, "customer1.Wijaya", "alice@example.com", 2);
    customer1.phoneNumber = "0812-3456-7890";
    customer1.street = "Jl. Sudirman No. 1";
    customer1.city = "Jakarta";
    customer1.postalCode = "10220";
    customer1.country = "Indonesia";
    manager.addCustomer(customer1);

    customer2 = new Customer(2, "customer2.Santoso", "bob@example.com", 3);
    customer2.phoneNumber = "0813-1111-2222";
    customer2.street = "Jl. Thamrin No. 5";
    customer2.city = "Jakarta";
    customer2.postalCode = "10310";
    customer2.country = "Indonesia";
    manager.addCustomer(customer2);

    manager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, 1, 2.5, 10));
    manager.addProduct(new Product(102, "Wireless Mouse", 350000, 1, 0.2, 50));
    manager.addProduct(new Product(103, "Mechanical Keyboard", 1200000, 1, 1.1, 20));
    manager.addProduct(new Product(201, "Clean Code (Book)", 450000, 2, 0.6, 30));

    Map<Integer, Integer> orderCart1 = new HashMap<>();
    orderCart1.put(101, 1);
    orderCart1.put(102, 2);
    order1 = manager.createOrder(
        1, orderCart1, "CREDIT_CARD", "REGULAR", null, false, null);
    order1.orderDate = fixDate;

    Map<Integer, Integer> orderCart2 = new HashMap<>();
    orderCart2.put(103, 2);
    orderCart2.put(201, 1);
    order2 = manager.createOrder(
        2, orderCart2, "E_WALLET", "EXPRESS", "DISKON10", false, null);
    order2.orderDate = fixDate;
  }

  private static Stream<Arguments> generateInvoiceData() {
    StringBuilder sb1 = new StringBuilder();
    sb1.append("====================================================\n");
    sb1.append("                LEGACY STORE                       \n");
    sb1.append("         Jl. Kemanggisan Ilir III No. 45            \n");
    sb1.append("              Jakarta Barat 11480                   \n");
    sb1.append("           Phone: (021) 1234-5678                   \n");
    sb1.append("           NPWP: 01.234.567.8-901.000               \n");
    sb1.append("====================================================\n");
    sb1.append("                   INVOICE                          \n");
    sb1.append("====================================================\n");
    sb1.append("Invoice #: INV-1001\n");
    sb1.append("Date: Wed Dec 23 22:04:40 WIB 2026\n\n");
    sb1.append("Bill To:\n");
    sb1.append("  customer1.Wijaya\n");
    sb1.append("  alice@example.com\n");
    sb1.append("  0812-3456-7890\n\n");
    sb1.append("Shipping Address:\n");
    sb1.append("  Jl. Sudirman No. 1\n");
    sb1.append("  Jakarta, 10220\n");
    sb1.append("  Indonesia\n");
    sb1.append("----------------------------------------------------\n");
    sb1.append(">>> MEMBER <<<\n\n");
    sb1.append("Item                             Qty   Unit Price     Subtotal\n");
    sb1.append("----------------------------------------------------\n");
    sb1.append("Laptop Gaming X1                   1  18500000.00  18500000.00\n");
    sb1.append("Wireless Mouse                     2    350000.00    700000.00\n");
    sb1.append("----------------------------------------------------\n");
    sb1.append("Subtotal:                                          19200000.00\n");
    sb1.append("Discount:                                           -960000.00\n");
    sb1.append("Shipping:                                             15000.00\n");
    sb1.append("Tax (11%):                                          2006400.00\n");
    sb1.append("====================================================\n");
    sb1.append("TOTAL (IDR):                                       20261400.00\n");
    sb1.append("====================================================\n");
    sb1.append("Payment Method: CREDIT_CARD\n");
    sb1.append("Shipping Method: REGULAR\n");
    sb1.append("Status: PAID\n\n");
    sb1.append("Thank you for your business!\n");
    sb1.append("====================================================\n");

    StringBuilder sb2 = new StringBuilder();
    sb2.append("====================================================\n");
    sb2.append("                LEGACY STORE                       \n");
    sb2.append("         Jl. Kemanggisan Ilir III No. 45            \n");
    sb2.append("              Jakarta Barat 11480                   \n");
    sb2.append("           Phone: (021) 1234-5678                   \n");
    sb2.append("           NPWP: 01.234.567.8-901.000               \n");
    sb2.append("====================================================\n");
    sb2.append("                   INVOICE                          \n");
    sb2.append("====================================================\n");
    sb2.append("Invoice #: INV-1002\n");
    sb2.append("Date: Wed Dec 23 22:04:40 WIB 2026\n\n");
    sb2.append("Bill To:\n");
    sb2.append("  customer2.Santoso\n");
    sb2.append("  bob@example.com\n");
    sb2.append("  0813-1111-2222\n\n");
    sb2.append("Shipping Address:\n");
    sb2.append("  Jl. Thamrin No. 5\n");
    sb2.append("  Jakarta, 10310\n");
    sb2.append("  Indonesia\n");
    sb2.append("----------------------------------------------------\n");
    sb2.append(">>> VIP CUSTOMER <<<\n\n");
    sb2.append("Item                             Qty   Unit Price     Subtotal\n");
    sb2.append("----------------------------------------------------\n");
    sb2.append("Mechanical Keyboard                2   1200000.00   2400000.00\n");
    sb2.append("Clean Code (Book)                  1    450000.00    450000.00\n");
    sb2.append("----------------------------------------------------\n");
    sb2.append("Subtotal:                                           2850000.00\n");
    sb2.append("Discount:                                           -712500.00\n");
    sb2.append("Shipping:                                             28000.00\n");
    sb2.append("Tax (11%):                                           235125.00\n");
    sb2.append("====================================================\n");
    sb2.append("TOTAL (IDR):                                        2400625.00\n");
    sb2.append("====================================================\n");
    sb2.append("Payment Method: E_WALLET\n");
    sb2.append("Shipping Method: EXPRESS\n");
    sb2.append("Status: PAID\n\n");
    sb2.append("Thank you for your business!\n");
    sb2.append("====================================================\n");

    return Stream.of(
        Arguments.of(order1, customer1, sb1.toString()),
        Arguments.of(order2, customer2, sb2.toString()));
  }

  @ParameterizedTest
  @MethodSource("generateInvoiceData")
  void testGenerateInvoice(Order order, Customer customer, String expectedInvoice) {
    String actualInvoice = invoice.generateInvoice(order, customer);
    assertEquals(expectedInvoice, actualInvoice);
  }

  private static Stream<Arguments> generateReceiptData() {
    StringBuilder sb1 = new StringBuilder();
    sb1.append("====================================================\n");
    sb1.append("                LEGACY STORE                       \n");
    sb1.append("         Jl. Kemanggisan Ilir III No. 45            \n");
    sb1.append("              Jakarta Barat 11480                   \n");
    sb1.append("====================================================\n");
    sb1.append("                  RECEIPT                          \n");
    sb1.append("====================================================\n");
    sb1.append("Receipt #: RCP-1001\n");
    sb1.append("Date: Wed Dec 23 22:04:40 WIB 2026\n");
    sb1.append("Customer: customer1.Wijaya\n");
    sb1.append("----------------------------------------------------\n");
    sb1.append("Laptop Gaming X1 x1 = Rp 1.85E7\n");
    sb1.append("Wireless Mouse x2 = Rp 700000.0\n");
    sb1.append("----------------------------------------------------\n");
    sb1.append("TOTAL: Rp 2.02614E7\n");
    sb1.append("Payment: CREDIT_CARD\n");
    sb1.append("====================================================\n");
    sb1.append("Thank you!\n");

    StringBuilder sb2 = new StringBuilder();
    sb2.append("====================================================\n");
    sb2.append("                LEGACY STORE                       \n");
    sb2.append("         Jl. Kemanggisan Ilir III No. 45            \n");
    sb2.append("              Jakarta Barat 11480                   \n");
    sb2.append("====================================================\n");
    sb2.append("                  RECEIPT                          \n");
    sb2.append("====================================================\n");
    sb2.append("Receipt #: RCP-1002\n");
    sb2.append("Date: Wed Dec 23 22:04:40 WIB 2026\n");
    sb2.append("Customer: customer2.Santoso\n");
    sb2.append("----------------------------------------------------\n");
    sb2.append("Mechanical Keyboard x2 = Rp 2400000.0\n");
    sb2.append("Clean Code (Book) x1 = Rp 450000.0\n");
    sb2.append("----------------------------------------------------\n");
    sb2.append("TOTAL: Rp 2400625.0\n");
    sb2.append("Payment: E_WALLET\n");
    sb2.append("====================================================\n");
    sb2.append("Thank you!\n");
    return Stream.of(
        Arguments.of(order1, customer1, sb1.toString()),
        Arguments.of(order2, customer2, sb2.toString()));
  }

  @ParameterizedTest
  @MethodSource("generateReceiptData")
  void testGenerateReceipt(Order order, Customer customer, String expectedReceipt) {
    String actualReceipt = invoice.generateReceipt(order, customer);
    assertEquals(expectedReceipt, actualReceipt);
  }
}
