import models.*;
import services.*;

public class Main {
    public static void main(String[] args) {
        Address addr1 = new Address("Lahore", 30);
        Order order1 = new Order("Wasi", 2, 500, addr1, true);

        OrderProcessor processor = new OrderProcessor();
        processor.processOrder(order1);

        Address addr2 = new Address("Karachi", 100);
        Order order2 = new Order("Ali", 1, 1200, addr2, false);
        processor.processOrder(order2);
    }
}
