package InventoryManagementSystem;

import java.util.LinkedList;

public class RecentView {
    private LinkedList<Item> recentItems;

    public RecentView() {
        recentItems = new LinkedList<>();
    }

    // Add item to recent view
    public void addRecentlyViewedItem(Item item) {
        // If already in list, remove it (so it's not duplicated)
        recentItems.remove(item);

        // If size reaches 10, remove the oldest (first) before adding new
        if (recentItems.size() >= 10) {
            recentItems.removeFirst();
            System.out.println("Removing oldest item to maintain recent view size");
        }

        recentItems.addLast(item); // Add to the end as most recent
    }

    // Get full recent items list
    public LinkedList<Item> getRecentItems() {
        return recentItems;
    }

    // Get most recently viewed item
    public Item getMostRecentItem() {
        return recentItems.peekLast();
    }
}
