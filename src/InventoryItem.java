public class InventoryItem {
    private final int itemId;
    private String itemName;
    private int stockQuantity;
    private int maxStockCapacity;
    private static int idGenerator = 1;

    public InventoryItem() {
        itemId = idGenerator++;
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

    private boolean isValidQuantity(int amount) {
        return amount > 0;
    }

    public boolean restock(int amount) {
        if (!isValidQuantity(amount) || amount > maxStockCapacity - stockQuantity) {
            return false;
        }
        stockQuantity += amount;
        return true;
    }

    public boolean sell(int amount) {
        if (!isValidQuantity(amount) || amount > stockQuantity) {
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
