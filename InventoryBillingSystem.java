import java.util.*;

class Item {
    int id;
    String name;
    double price;
    int stock;

    Item(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}

public class InventoryBillingSystem {

    static HashMap<Integer, Item> inventory = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Inventory Billing System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Update Stock");
            System.out.println("3. Remove Item");
            System.out.println("4. View Inventory");
            System.out.println("5. Search Item");
            System.out.println("6. Generate Bill");
            System.out.println("7. View Low Stock Items");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    updateStock();
                    break;
                case 3:
                    removeItem();
                    break;
                case 4:
                    viewInventory();
                    break;
                case 5:
                    searchItem();
                    break;
                case 6:
                    generateBill();
                    break;
                case 7:
                    viewLowStock();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 8);
    }

    static void addItem() {

        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();

        inventory.put(id, new Item(id, name, price, stock));

        System.out.println("Item added successfully!");
    }

    static void updateStock() {

        System.out.print("Enter Item ID: ");
        int id = sc.nextInt();

        if (inventory.containsKey(id)) {

            System.out.print("Enter New Stock: ");
            int stock = sc.nextInt();

            inventory.get(id).stock = stock;

            System.out.println("Stock updated!");
        } else {
            System.out.println("Item not found!");
        }
    }

    static void viewInventory() {

        System.out.println("\n--- Inventory ---");

        for (Item item : inventory.values()) {
            System.out.println(
                    "ID: " + item.id +
                    " Name: " + item.name +
                    " Price: " + item.price +
                    " Stock: " + item.stock);
        }
    }

    static void generateBill() {

        double total = 0;

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter Item ID: ");
            int id = sc.nextInt();

            if (inventory.containsKey(id)) {

                Item item = inventory.get(id);

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                if (qty <= item.stock) {

                    double cost = qty * item.price;
                    total += cost;

                    item.stock -= qty;

                    System.out.println(item.name + " x " + qty + " = " + cost);

                } else {
                    System.out.println("Not enough stock!");
                }

            } else {
                System.out.println("Item not found!");
            }
        }

        System.out.println("Total Bill = " + total);
    }

    static void removeItem() {

        System.out.print("Enter Item ID to remove: ");
        int id = sc.nextInt();

        if (inventory.remove(id) != null) {
            System.out.println("Item removed from inventory.");
        } else {
            System.out.println("Item not found!");
        }
    }

    static void searchItem() {

        System.out.print("Enter Item ID or name to search: ");
        sc.nextLine();
        String query = sc.nextLine().trim();

        boolean found = false;

        // Try parse as ID first
        try {
            int id = Integer.parseInt(query);
            if (inventory.containsKey(id)) {
                Item item = inventory.get(id);
                System.out.println("Found: " + item.name + " (ID: " + item.id + ") Price: " + item.price + " Stock: " + item.stock);
                found = true;
            }
        } catch (NumberFormatException ignored) {
            // Not an integer, fall back to name search
        }

        if (!found) {
            for (Item item : inventory.values()) {
                if (item.name.equalsIgnoreCase(query)) {
                    System.out.println("Found: " + item.name + " (ID: " + item.id + ") Price: " + item.price + " Stock: " + item.stock);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Item not found!");
        }
    }

    static void viewLowStock() {
        System.out.print("Show items with stock below (enter threshold): ");
        int threshold = sc.nextInt();

        System.out.println("\n--- Low Stock Items (" + threshold + " or less) ---");
        boolean any = false;

        for (Item item : inventory.values()) {
            if (item.stock <= threshold) {
                System.out.println(
                        "ID: " + item.id +
                        " Name: " + item.name +
                        " Price: " + item.price +
                        " Stock: " + item.stock);
                any = true;
            }
        }

        if (!any) {
            System.out.println("No items with stock at or below " + threshold + ".");
        }
    }
}