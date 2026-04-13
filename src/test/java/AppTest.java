import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testValidOrder() {
        App app = new App();
        Order order = new Order("Roy", "Pizza", 2, 200);

        assertTrue(app.placeOrder(order));
    }

    @Test
    void testInvalidCustomerName() {
        App app = new App();
        Order order = new Order("", "Burger", 1, 100);

        assertFalse(app.placeOrder(order));
    }

    @Test
    void testInvalidQuantity() {
        App app = new App();
        Order order = new Order("Roy", "Pasta", 0, 150);

        assertFalse(app.placeOrder(order));
    }

    @Test
    void testInvalidPrice() {
        App app = new App();
        Order order = new Order("Roy", "Sandwich", 1, 0);

        assertFalse(app.placeOrder(order));
    }
}