# ShopEase – Order Management System

A console-based Order Management System developed using **Java** and **Object-Oriented Programming (OOP)** principles.

The application allows users to manage products, create customer orders, process payments, and track order status through a simple menu-driven interface.

## Features

- **View Products:** Display all available products with their prices and pricing details.
- **Create Orders:** Create a new order for a customer.
- **Add Products:** Add products and quantities to an existing order.
- **Remove Products:** Remove products from pending orders.
- **View Order Details:** Display customer information, order items, quantities, totals, and payment details.
- **Payment Processing:** Support multiple payment methods:
  - Cash on Delivery
  - Card Payment
  - Wallet Payment
- **Order Management:** Ship, deliver, and cancel orders.
- **View All Orders:** Display a summary of all created orders.

## OOP Concepts Applied

This project demonstrates several Object-Oriented Programming concepts:

- **Encapsulation:** Using private fields and public methods to control access to data.
- **Inheritance:** Creating specialized product and payment classes.
- **Abstraction:** Using abstract classes and interfaces to define common behaviors.
- **Polymorphism:** Handling different product types and payment methods through common references.
- **Enums:** Managing order statuses using `OrderStatus`.
- **Collections:** Using Java collections to store and manage products and orders.
- **Exception Handling:** Handling invalid inputs and business rule violations.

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
└── WalletPayment.java
```

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Exception Handling

## How to Run

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Open the project in IntelliJ IDEA or any Java IDE.

3. Make sure all Java files are in the correct package or source directory.

4. Run `Main.java`.

5. Follow the menu options displayed in the console.

## Application Menu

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

## Project Goal

The main goal of this project is to apply Java OOP concepts in a practical application by designing a structured order management system with product management, payment processing, and order lifecycle operations.

---

**Developed as a Java Object-Oriented Programming Assignment.**
