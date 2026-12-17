# ShopEase – Order Management System

A console-based Order Management System developed using **Java** for a home and office products store.

The application helps store staff manage customer orders, calculate product prices, process simulated payments, and track order status from creation to delivery or cancellation.

---

## Project Overview

ShopEase sells different types of products, including wireless mice, USB-C cables, notebooks, desk lamps, glass vases, and ceramic mug sets.

This application provides a simple menu-driven solution for managing products, customer orders, payments, and order status.

All data is stored in memory during program execution. No database, file storage, or external payment gateway is used.

## Features

- **Product Catalog:** View all available products, their prices, and pricing rules.
- **Order Creation:** Create customer orders with automatically generated unique IDs.
- **Product Management:** Add or remove products from pending orders.
- **Automatic Price Calculation:** Calculate order totals based on each product's pricing rule.
- **Payment Processing:** Support three simulated payment methods:
  - Cash on Delivery
  - Card Payment
  - Wallet Payment
- **Payment Validation:** Apply payment fees and check available limits or balances.
- **Order Status Management:** Manage the order lifecycle:
  - PENDING
  - PAID
  - SHIPPED
  - DELIVERED
  - CANCELLED
- **Order Cancellation:** Cancel eligible orders and calculate the refundable amount.
- **Order Details:** Display order items, quantities, totals, payment information, and status.
- **Order Summary:** View all created orders.

## OOP Concepts Applied

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields, validation, and controlled access through getters and methods. |
| Inheritance | RegularProduct, BulkProduct, and FragileProduct extend Product. |
| Abstraction | Product is an abstract class defining common product behavior. |
| Interfaces | PaymentMethod defines the contract for payment implementations. |
| Runtime Polymorphism | Product and PaymentMethod references invoke overridden methods according to the actual object. |
| Enums | OrderStatus stores status labels and controls allowed status transitions. |
| Composition | Order contains multiple OrderItem objects. |
| Exception Handling | IllegalArgumentException and IllegalStateException handle invalid input and operations. |

## Product Types

The system supports three product pricing strategies:

| Product Type | Pricing Rule |
|---|---|
| Regular Product | Base Price × Quantity |
| Bulk Product | Base Price × Quantity, with a discount when the quantity reaches the required threshold. |
| Fragile Product | (Base Price + Packaging Fee) × Quantity |

### Initial Product Catalog

| ID | Product | Type | Base Price |
|---|---|---|---:|
| P1 | Wireless Mouse | Regular | 350.00 |
| P2 | USB-C Cable | Bulk | 120.00 |
| P3 | Glass Vase | Fragile | 480.00 |
| P4 | Notebook A5 | Bulk | 45.00 |
| P5 | Desk Lamp | Regular | 900.00 |
| P6 | Ceramic Mug Set | Fragile | 260.00 |

All prices are in Egyptian Pounds (EGP).

## Payment Methods

| Payment Method | Fee | Payment Condition |
|---|---:|---|
| Cash on Delivery | 25.00 EGP | Accepted when the amount is not more than 5000.00 EGP. |
| Card | 2% of order total | Accepted when the amount does not exceed the available card limit. |
| Wallet | 0.00 EGP | Accepted when the wallet balance covers the amount. |

A declined payment does not change the order status or payment information.

## Order Status Lifecycle

```text
PENDING
   |
   | Successful Payment
   v
  PAID
   |
   | Ship Order
   v
 SHIPPED
   |
   | Deliver Order
   v
DELIVERED
```

Orders can also be cancelled while they are PENDING or PAID.

When a paid order is cancelled, the customer receives a refund equal to the order total. The payment fee is not refunded.

## Project Structure

```text
ShopEase/
│
├── Main.java
├── Store.java
├── Order.java
├── OrderItem.java
├── OrderStatus.java
│
├── Product.java
├── RegularProduct.java
├── BulkProduct.java
├── FragileProduct.java
│
├── PaymentMethod.java
├── CashOnDelivery.java
├── CardPayment.java
├── WalletPayment.java
│
├── README.md
└── sample-run.txt
```

## Technologies Used

- Java
- Java Collections Framework
- Object-Oriented Programming
- Exception Handling
- Standard Java Development Kit (JDK)

## Getting Started

### Prerequisites

- Java Development Kit (JDK) installed.
- IntelliJ IDEA, VS Code, or any Java IDE.
- Terminal or command prompt.

Check your Java installation:

```bash
java -version
javac -version
```

### Compile and Run

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Navigate to the project directory:

```bash
cd ShopEase
```

3. Compile all Java source files:

```bash
javac *.java
```

4. Run the application:

```bash
java Main
```

**Note:** These commands assume that all Java files are in the same directory and do not declare a package. If packages are used, compile and run from the appropriate source directory.

## Console Menu

```text
===== ShopEase Order Manager =====

1. View products
2. Create new order
3. Add product to order
4. Remove product from order
5. View order details
6. Pay for order
7. Ship order
8. Mark order as delivered
9. Cancel order
10. View all orders
0. Exit
```

The application continues running until the user selects `0`.

## Validation and Error Handling

The application validates user input and business operations, including:

- Empty or invalid customer names.
- Unknown product or order IDs.
- Invalid quantities.
- Invalid card and wallet information.
- Payment declines.
- Invalid order status transitions.
- Attempts to modify orders after payment.

Errors are handled using standard Java exceptions and displayed through the console menu.

---

**Developed with Java.**
