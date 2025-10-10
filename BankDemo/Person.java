// Description: Represents a person with a first name, last name, and address.
// Author: Brandon Maloney & SD14
// Date: 2025-10-05

package BankDemo;

public class Person {
    private String lastName;
    private String firstName;
    private Address home;

    public Person(String last, String first, Address residence) {
        this.lastName = last;
        this.firstName = first;
        this.home = residence;
    }

    public String toString() {
        return firstName + " " + lastName + ", " + home.toString();
    }
}
