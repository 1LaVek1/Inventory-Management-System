# Inventory Management System

Practical Work 3, Variant 04. A Java console application demonstrating encapsulation and data validation using inventory items.

## Features

- Create three inventory items with automatically generated IDs.
- Display all items and find an item by ID.
- Restock and sell items within the available stock and capacity.
- Check stock quantity and change the maximum capacity.
- Reject invalid values without changing the item.

## Run

Open the project in IntelliJ IDEA, select a JDK (17 or newer), and run `Main.main()`.

Alternatively, from the project directory:

```text
javac -d out src/InventoryItem.java src/Main.java
java -cp out Main
```

Choose a menu option and enter an item ID when prompted. Options 2 and 3 also ask for a quantity. Option 5 asks for a new capacity. Enter 0 to exit.

## Validation example

Item 2 starts with 40 units and a capacity of 100. Restocking 20 succeeds and leaves 60 units. Restocking -2 or 0 is rejected. Selling 15 leaves 45 units. Restocking 60, selling 50, and changing the capacity to -1 are rejected. Searching for ID 999 reports that the object was not found.
