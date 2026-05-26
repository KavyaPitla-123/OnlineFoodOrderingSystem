
import java.util.*;

public class FoodOrderingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<FoodItem> menu = new ArrayList<>();

        menu.add(new FoodItem(1, "Burger", 120));
        menu.add(new FoodItem(2, "Pizza", 250));
        menu.add(new FoodItem(3, "Biryani", 200));
        menu.add(new FoodItem(4, "Pasta", 180));
        menu.add(new FoodItem(5, "Sandwich", 100));

        Order order = new Order();

        try {
            while (true) {

                System.out.println("\n===== ONLINE FOOD ORDERING SYSTEM =====");
                System.out.println("1. Display Menu");
                System.out.println("2. Add to Cart");
                System.out.println("3. Generate Bill");
                System.out.println("4. Track Order");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("\n----- MENU -----");
                        for (FoodItem item : menu) {
                            System.out.println(item);
                        }
                        break;

                    case 2:
                        System.out.print("Enter Food ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();

                        boolean found = false;

                        for (FoodItem item : menu) {
                            if (item.getId() == id) {
                                order.addItem(item, qty);
                                System.out.println(item.getName() + " added to cart.");
                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Invalid Food ID!");
                        }
                        break;

                    case 3:
                        order.displayBill();
                        break;

                    case 4:
                        order.trackOrder();
                        break;

                    case 5:
                        System.out.println("Thank You for Using the System!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input! Please enter numbers only.");
        }
    }
}
