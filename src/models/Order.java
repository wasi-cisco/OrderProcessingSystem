package models;

import utils.Constants;

public class Order {
    private String userName;
    private int quantity;
    private double price;
    private Address shippingAddress;
    private boolean isUrgent;

    public Order(String userName, int quantity, double price, Address shippingAddress, boolean isUrgent) {
        this.userName = userName;
        this.quantity = quantity;
        this.price = price;
        this.shippingAddress = shippingAddress;
        this.isUrgent = isUrgent;
    }

    public double calculateTotal() {
        double total = quantity * price;
        if (isUrgent) total += Constants.URGENT_ORDER_SURCHARGE;
        return total;
    }

    public String getUserName() { return userName; }
    public Address getShippingAddress() { return shippingAddress; }
    public boolean isUrgent() { return isUrgent; }
}
