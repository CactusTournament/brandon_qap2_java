# CreditCard Java Project

A Java application simulating a simple credit card system using object-oriented principles. Demonstrates aggregation, copy constructors, and secure object handling.

---

## Purpose

Showcase object-oriented programming concepts:
- **Aggregation** ("has-a" relationships)
- **Encapsulation**
- **Copy constructors**

Interact with a credit card system to understand balances, credit limits, and payments.

---

## How to Use

Compile and run the application:

```bash
javac *.java
java CreditCardDemo
```

Runs the `CreditCardDemo` class with sample transactions.

---

## Classes Included

| Class              | Description                                      |
|--------------------|--------------------------------------------------|
| `Money.java`       | Monetary amounts, arithmetic & comparison        |
| `Address.java`     | Mailing address                                  |
| `Person.java`      | Person with name and address                     |
| `CreditCard.java`  | Credit card with owner, balance, credit limit    |
| `CreditCardDemo.java` | Demonstrates credit card system functionality |

---

## Example Output

```
Diane Christie, 237J Harvey Hall, Menomonie, WI 54751
Balance: $0.00
Credit Limit: $1000.00

Attempt to charge $200.00
Charge: $200.00
Balance: $200.00

Attempt to charge $10.02
Charge: $10.02
Balance: $210.02

Attempt to pay $25.00
Payment: $25.00
Balance: $185.02

Attempt to charge $990.00
Exceeds credit limit
Balance: $185.02
```

---

## How to Run the Tests

Manual testing via `CreditCardDemo.java`.  
Modify amounts or create additional `CreditCard` objects to test scenarios.

---

## Authors

Created by **Brandon Maloney & SD14**