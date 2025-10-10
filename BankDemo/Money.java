// Description: Represents an amount of money with dollars and cents, supporting basic arithmetic and comparison.
// Author: Brandon Maloney & SD14
// Date: 2025-10-05

package BankDemo;

public class Money {
    private long dollars;
    private long cents;

    // Constructors
    public Money(double amount) {
        long totalCents = Math.round(amount * 100);
        this.dollars = totalCents / 100;
        this.cents = totalCents % 100;
    }

    // Copy constructor
    public Money(Money other) {
        this.dollars = other.dollars;
        this.cents = other.cents;
    }

    // Add another Money object
    public Money add(Money other) {
        double total = this.toDouble() + other.toDouble();
        return new Money(total);
    }

    // Subtract another Money object
    public Money subtract(Money other) {
        double total = this.toDouble() - other.toDouble();
        return new Money(total);
    }

    // Compare if greater than another Money object
    public boolean greaterThan(Money other) {
        return this.toDouble() > other.toDouble();
    }

    // Convert to double
    public double toDouble() {
        return dollars + cents / 100.0;
    }

    // String representation
    public String toString() {
        return String.format("$%.2f", toDouble());
    }
}
