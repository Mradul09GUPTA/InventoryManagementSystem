package InventoryManagementSystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Item item = new Item("020", "Laptop", 999.99, 10);
        Item item2 = new Item("021", "Smartphone", 499.99, 20);
        Item item3 = new Item("022", "Headphones", 199.99, 30);
        Item item4 = new Item("023", "Keyboard", 49.99, 25);
        Item item5 = new Item("024", "Mouse", 29.99, 50);
        Item item6 = new Item("025", "Monitor", 159.99, 15);
        Item item7 = new Item("026", "Printer", 89.99, 12);
        Item item8 = new Item("027", "Webcam", 39.99, 18);
        Item item9 = new Item("028", "Speaker", 79.99, 22);
        Item item10 = new Item("029", "USB Hub", 19.99, 35);
        Item item11 = new Item("030", "External Hard Drive", 129.99, 8);
        List<Item> items = new ArrayList<>();
        items.add(item);
        items.add(item2);
        items.add(item3);
        items.add(item4);
        Collections.sort(items);
        for (Item i : items) {
            System.out.println("ID: " + i.getId() + ", Name: " + i.getName() + ", Price: " + i.getPrice()
                    + ", Quantity: " + i.getQuantity());
        }
        Inventory<Item> inventory = new Inventory<>();
        try {
            inventory.addItem(item);
            inventory.addItem(item2);
            inventory.addItem(item3);
            inventory.addItem(item4); // This will throw DuplicateItemException
        } catch (DuplicateItemException | InvalidQuantityException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Items in inventory:");
        for (Item i : inventory.getAllItems()) {
            System.out.println("ID: " + i.getId() + ", Name: " + i.getName() + ", Price: " + i.getPrice()
                    + ", Quantity: " + i.getQuantity());
        }
        // Example of removing an item
        inventory.removeItem("002");
        System.out.println("Items in inventory after removal:");
        for (Item i : inventory.getAllItems()) {
            System.out.println("ID: " + i.getId() + ", Name: " + i.getName() + ", Price: " + i.getPrice()
                    + ", Quantity: " + i.getQuantity());
        }
        // Example of getting an item
        Item retrievedItem = inventory.getItem("001");
        if (retrievedItem != null) {
            System.out.println("Retrieved Item: ID: " + retrievedItem.getId() + ", Name: " + retrievedItem.getName()
                    + ", Price: " + retrievedItem.getPrice() + ", Quantity: " + retrievedItem.getQuantity());
        }

        // Example of Clothing and Electronics
        Clothing clothingItem = new Clothing("004", "T-Shirt", 19.99, 50, "M");

        Electronics electronicsItem = new Electronics("005", "Smartwatch", 199.99, 15, 2);
        try {
            inventory.addItem(clothingItem);
            inventory.addItem(electronicsItem);
        } catch (DuplicateItemException | InvalidQuantityException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Items in inventory after adding Clothing and Electronics:");
        for (Item i : inventory.getAllItems()) {

            System.out.println("ID: " + i.getId() + ", Name: " + i.getName() + ", Price: " + i.getPrice()
                    + ", Quantity: " + i.getQuantity());
        }
        // Display Clothing and Electronics specific details
        System.out.println("Clothing Item Size: " + clothingItem.getSize());
        System.out.println("Electronics Item Warranty: " + electronicsItem.getWarranty() + " years");
        clothingItem.setSize("L");
        electronicsItem.setWarranty(3);
        System.out.println("Updated Clothing Item Size: " + clothingItem.getSize());
        System.out.println("Updated Electronics Item Warranty: " + electronicsItem.getWarranty() + " years");

        // Example of handling InvalidQuantityException

        try {
            Clothing invalidClothingItem = new Clothing("006", "Invalid T-Shirt", 15.99, -5, "S");
            inventory.addItem(invalidClothingItem); // This will throw InvalidQuantityException
        } catch (InvalidQuantityException | DuplicateItemException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Items in inventory after attempting to add invalid Clothing item:");
        try {
            Electronics invalidElectronicsItem = new Electronics(null, "Invalid Laptop", 799.99, 100, 1);
            inventory.addItem(invalidElectronicsItem); // This will throw InvalidQuantityException
        } catch (InvalidQuantityException | DuplicateItemException e) {
            System.out.println(e.getMessage());
        }

        Item item12 = new Item(null, "Pen", 10.0, 5);

        try {
            inventory.addItem(item12);
            System.out.println("❌ testAddItemWithNullId FAILED — exception not thrown");
        } catch (InvalidQuantityException e) {
            System.out.println("✅ testAddItemWithNullId PASSED — " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ testAddItemWithNullId FAILED — wrong exception: " + e);
        }

        RecentView recentView = new RecentView();

        recentView.addRecentlyViewedItem(item);
        recentView.addRecentlyViewedItem(item2);
        recentView.addRecentlyViewedItem(item3);
        recentView.addRecentlyViewedItem(clothingItem);
        recentView.addRecentlyViewedItem(electronicsItem);
        recentView.addRecentlyViewedItem(item4);

        recentView.addRecentlyViewedItem(item5);
        recentView.addRecentlyViewedItem(item6);
        recentView.addRecentlyViewedItem(item7);                                    
        recentView.addRecentlyViewedItem(item8);
        recentView.addRecentlyViewedItem(item9);
        recentView.addRecentlyViewedItem(item10);
        recentView.addRecentlyViewedItem(item11);
        System.out.println("Recent Items Viewed:");
        for (Item recentItem : recentView.getRecentItems()) {
            System.out.println("ID: " + recentItem.getId() + ", Name: " + recentItem.getName() + ", Price: "
                    + recentItem.getPrice() + ", Quantity: " + recentItem.getQuantity());
        }
        Item mostRecentItem = recentView.getMostRecentItem();
        if (mostRecentItem != null) {
            System.out.println(
                    "Most Recently Viewed Item: ID: " + mostRecentItem.getId() + ", Name: " + mostRecentItem.getName()
                            + ", Price: " + mostRecentItem.getPrice() + ", Quantity: " + mostRecentItem.getQuantity());
        } else {
            System.out.println("No items viewed recently.");
        }

    }

}
