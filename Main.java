public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        InventoryItem[] items = new InventoryItem[3];
        items[0] = new InventoryItem();
        items[0].setItemName("Sample A");
        items[0].setMaxStockCapacity(150);
        items[1] = new InventoryItem("Sample B", 40, 100);
        items[2] = new InventoryItem("Sample C", 40, 100);

        boolean running = true;
        do {
            System.out.println("\n1. Display all objects");
            System.out.println("2. Restock");
            System.out.println("3. Sell");
            System.out.println("4. Check stockQuantity");
            System.out.println("5. Change maxStockCapacity");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Please enter a number.");
                continue;
            }

            switch (scanner.nextInt()) {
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
                    InventoryItem item2 = findItem(items, scanner);
                    if (item2 != null) {
                        System.out.print("Enter amount: ");
                        int amount2 = scanner.nextInt();
                        if (item2.restock(amount2)) {
                            System.out.println("Restock accepted. State = " + item2.getStockQuantity());
                        } else {
                            System.out.println("Restock rejected. State unchanged = " + item2.getStockQuantity());
                        }
                    }
                    break;

                case 3:
                    InventoryItem item3 = findItem(items, scanner);
                    if (item3 != null) {
                        System.out.print("Enter amount: ");
                        int amount3 = scanner.nextInt();
                        if (item3.sell(amount3)) {
                            System.out.println("Sale accepted. State = " + item3.getStockQuantity());
                        } else {
                            System.out.println("Sale rejected. State unchanged = " + item3.getStockQuantity());
                        }
                    }
                    break;

                case 4:
                    InventoryItem item4 = findItem(items, scanner);
                    if (item4 != null) {
                        System.out.println("Current stockQuantity = " + item4.getStockQuantity());
                    }
                    break;

                case 5:
                    InventoryItem item5 = findItem(items, scanner);
                    if (item5 != null) {
                        System.out.print("Enter new maxStockCapacity: ");
                        int newLimit = scanner.nextInt();
                        item5.setMaxStockCapacity(newLimit);
                        System.out.println("Limit is now " + item5.getMaxStockCapacity());
                    }
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        } while (running);

        scanner.close();
    }

    private static InventoryItem findItem(InventoryItem[] items, Scanner scanner) {
        System.out.print("Enter item ID: ");
        int id = scanner.nextInt();
        for (int j = 0; j < items.length; j++) {
            if (items[j].getItemId() == id) {
                return items[j];
            }
        }
        System.out.println("Object not found.");
        return null;
    }
}
