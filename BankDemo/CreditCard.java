// Description: Simulates a credit card account with an owner, balance, and credit limit.
// Author: Brandon Maloney & SD14
// Date: 2025-10-05

package BankDemo;

public class CreditCard {
    private Person owner;
    private Money balance;
    private Money creditLimit;

    public CreditCard(Person newCardHolder, Money limit) {
        owner = newCardHolder;
        creditLimit = new Money(limit); // use copy constructor
        balance = new Money(0);         // initialize to $0.00
    }

    // Get a copy of the balance
    public Money getBalance() {
        return new Money(balance);
    }

    // Get a copy of the credit limit
    public Money getCreditLimit() {
        return new Money(creditLimit);
    }

    // Get owner info as String
    public String getPersonals() {
        return owner.toString();
    }

    // Charge the card
    public void charge(Money amount) {
        Money newBalance = balance.add(amount);
        if (newBalance.greaterThan(creditLimit)) {
            System.out.println("Exceeds credit limit");
        } else {
            balance = newBalance;
            System.out.println("Charge: " + amount);
        }
    }

    // Make a payment
    public void payment(Money amount) {
        balance = balance.subtract(amount);
        System.out.println("Payment: " + amount);
    }
}
