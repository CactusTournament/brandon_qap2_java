// Description: Represents a mailing address with street, city, state, and ZIP code.
// Author: Brandon Maloney & SD14
// Date: 2025-10-05

package BankDemo;

public class Address {
    private String street;
    private String city;
    private String state;
    private String zip;

    public Address(String street, String city, String state, String zip) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zip = zip;
    }

    public String toString() {
        return street + ", " + city + ", " + state + " " + zip;
    }
}
