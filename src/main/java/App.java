import java.util.ArrayList;
import java.util.List;

class Order {
    String customerName;
    String foodItem;
    int quantity;
    double price;

    public Order(String customerName, String foodItem, int quantity, double price) {
        this.customerName = customerName;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.price = price;
    }

    public double getTotalPrice() {
        return quantity * price;
    }
}

public class App {

    private List<Order> orders = new ArrayList<>();

    // Order placement logic
    public boolean placeOrder(Order order) {

        if (order.customerName == null || order.customerName.isEmpty()) {
            return false;
        }

        if (order.quantity <= 0) {
            return false;
        }

        if (order.price <= 0) {
            return false;
        }

        orders.add(order);
        return true;
    }

    // Get all orders
    public List<Order> getOrders() {
        return orders;
    }
}