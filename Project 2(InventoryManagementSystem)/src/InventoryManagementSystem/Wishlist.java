package InventoryManagementSystem;

import java.util.Set;

public class Wishlist {
    Set<Item> wishlistItems;

    public Wishlist() {
        this.wishlistItems = new java.util.HashSet<>();
    }
    // Add item to wishlist
    public void addItemToWishlist(Item item) {
        // If the item is already in the wishlist, do nothing
        if (wishlistItems.contains(item)) {
            System.out.println("Item " + item.getId() + " is already in the wishlist.");
            return;
        }
        wishlistItems.add(item);
    }
    // Remove item from wishlist
    public void removeItemFromWishlist(Item item) {
        // If the item is in the wishlist, remove it
        if (wishlistItems.contains(item)) {
            wishlistItems.remove(item);
        } else {
            System.out.println("Item " + item.getId() + " is not in the wishlist.");
        }
    }
    
}
