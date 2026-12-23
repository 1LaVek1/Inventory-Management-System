import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InventoryItem[] items = new InventoryItem[3];
        items[0] = new InventoryItem();
        items[0].setItemName("Desk Organizer");
        items[0].setMaxStockCapacity(150);
        items[1] = new InventoryItem("USB Cable", 40, 100);
        items[2] = new InventoryItem("Mouse Pad", 40, 100);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            do {
                printMenu();
                Integer option = readInt(scanner, "Choose an option: ");
                if (option == null) {
                    break;
                }
                switch (option) {
                    case 0:
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                    case 1:
                        for (int j = 0; j < items.length; j++) {
                            System.out.println(items[j]);
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        InventoryItem selected = findItem(items, scanner);
                        if (selected != null) {
                            performOperation(option, selected, scanner);
                        }
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } while (running);
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Display all objects");
        System.out.println("2. Restock");
        System.out.println("3. Sell");
        System.out.println("4. Check stockQuantity");
        System.out.println("5. Change maxStockCapacity");
        System.out.println("0. Exit");
    }

    private static Integer readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (scanner.hasNext()) {
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            scanner.next();
            System.out.print("Please enter a whole number: ");
        }
        return null;
    }

    private static InventoryItem findItem(InventoryItem[] items, Scanner scanner) {
        Integer id = readInt(scanner, "Enter item ID: ");
        if (id == null) {
            return null;
        }
        for (InventoryItem item : items) {
            if (item.getItemId() == id) {
                return item;
            }
        }
        System.out.println("Object not found.");
        return null;
    }

    private static void performOperation(int option, InventoryItem item, Scanner scanner) {
        if (option == 4) {
            System.out.println("Current stockQuantity = " + item.getStockQuantity());
            return;
        }
        Integer value = readInt(scanner, option == 5 ? "Enter new maxStockCapacity: " : "Enter amount: ");
        if (value == null) {
            return;
        }
        if (option == 2) {
            boolean accepted = item.restock(value);
            System.out.println("Restock " + (accepted ? "accepted" : "rejected")
                    + ". State = " + item.getStockQuantity());
        } else if (option == 3) {
            boolean accepted = item.sell(value);
            System.out.println("Sale " + (accepted ? "accepted" : "rejected")
                    + ". State = " + item.getStockQuantity());
        } else {
            boolean valid = value > 0 && value >= item.getStockQuantity();
            item.setMaxStockCapacity(value);
            System.out.println((valid ? "Limit updated" : "Limit rejected")
                    + ". Limit = " + item.getMaxStockCapacity());
        }
    }
}
