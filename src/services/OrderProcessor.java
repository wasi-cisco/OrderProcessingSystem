package services;

import models.Order;

public class OrderProcessor {
    public void processOrder(Order order) {
        System.out.println("Processing order for: " + order.getUserName());
        System.out.println("Shipping distance: " + order.getShippingAddress().getDistance());
        System.out.println("Total amount: " + order.calculateTotal());
        System.out.println(order.isUrgent() ? "Urgent order applied!" : "Normal order");
        System.out.println("Order processed successfully!\n");
    }
}
