public class InventoryItem {
    private int itemId;
    private String itemName;
    private int stockQuantity;
    private int maxStockCapacity;
    private static int idGenerator = 1;

    public InventoryItem() {
        itemId = idGenerator;
        idGenerator++;
        itemName = "Unknown";
        stockQuantity = 0;
        maxStockCapacity = 100;
    }

    public InventoryItem(String name, int quantity, int maxCapacity) {
        this();
        setItemName(name);
        setMaxStockCapacity(maxCapacity);
        if (quantity >= 0 && quantity <= maxStockCapacity) {
            stockQuantity = quantity;
        }
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public int getMaxStockCapacity() {
        return maxStockCapacity;
    }

    public void setItemName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            itemName = name;
        }
    }

    public void setMaxStockCapacity(int value) {
        if (value > 0 && value >= stockQuantity) {
            maxStockCapacity = value;
        }
    }

    public boolean restock(int amount) {
        if (amount <= 0 || stockQuantity + amount > maxStockCapacity) {
            return false;
        }
        stockQuantity += amount;
        return true;
    }

    public boolean sell(int amount) {
        if (amount <= 0 || amount > stockQuantity) {
            return false;
        }
        stockQuantity -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "ID: " + itemId + ", Name: " + itemName
                + ", State: " + stockQuantity + ", Limit: " + maxStockCapacity;
    }
}
