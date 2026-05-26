
import java.util.*;

public class Order {
    private List<CartItem> cartItems;

    public Order() {
        cartItems = new ArrayList<>();
    }

    public void addItem(FoodItem foodItem, int quantity) {
        cartItems.add(new CartItem(foodItem, quantity));
    }

    public void displayBill() {
        double total = 0;

        System.out.println("\n========= BILL =========");

        for (CartItem item : cartItems) {
            System.out.println(item);
            total += item.getTotalPrice();
        }

        System.out.println("------------------------");
        System.out.println("Total Amount: ₹" + total);
        System.out.println("========================");
    }

    public void trackOrder() {
        System.out.println("\nOrder Status:");
        System.out.println("1. Order Placed");
        System.out.println("2. Preparing Food");
        System.out.println("3. Out for Delivery");
        System.out.println("4. Delivered");
    }
}
