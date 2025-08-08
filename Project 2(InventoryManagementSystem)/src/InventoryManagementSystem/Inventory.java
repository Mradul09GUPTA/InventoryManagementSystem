package InventoryManagementSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Inventory<T extends Item  > {
    private HashMap<String, T> items;

    public Inventory() {
        this.items = new HashMap<>();
    }

    public void addItem(T item) throws DuplicateItemException, InvalidQuantityException  {
         if(item.getId() == null || item.getId().isEmpty()) {
            // Check if the item ID is null or empty
            // If it is, throw an InvalidQuantityException
            throw new InvalidQuantityException("Item ID cannot be null or empty");
        }
       if(item.getQuantity() < 0){
            // Check if the quantity is less than zero
            // If it is, throw an InvalidQuantityException
            throw new InvalidQuantityException("Quantity is less than equal to zero which is invalid");
        }
        if(items.containsKey(item.getId())) {
            // If the item already exists in the inventory, throw a DuplicateItemException
            // This is a custom exception that you need to define
            // For example:
            // throw new DuplicateItemException("Item " + item.getId() + " already exists");
//            System.out.println("Item " + item.getId() + " already exists");
            throw new DuplicateItemException("Item " + item.getId() + " already exists");
        }
       // If the item does not exist, add it to the inventory
        // You can use the put() method of the HashMap to add the item
        // For example:
        // items.put(item.getId(), item);
        items.put(item.getId(), item);
     
    }

    public void removeItem(String id) {
        // Check if the item with the given ID exists in the inventory
        // If it does, remove it from the inventory
        // If it doesn't, do nothing
        if (items.containsKey(id)) {
            items.remove(id);
        }

    }

    public T getItem(String id){
        // Check if the item with the given ID exists in the inventory
        // If it does, return the item
        // If it doesn't, return null
     if(items.containsKey(id)) {
            return items.get(id);
        }

        return null;

    }
    public List <T> getAllItems(){
        // Return a list of all items in the inventory
        // You can use the values() method of the HashMap to get a collection of all items
        // Then convert it to a list and return it
        // For example:
        // return new ArrayList<>(items.values());
        return new ArrayList<>(items.values());
    }
    public   List<T>  filterByPriceRange(double minPrice, double maxPrice) {
        // Filter items by price range
        // Return a list of items that fall within the specified price range
        List<T> filteredItems = new ArrayList<>();
        for(T item : items.values()) {
            if(item.getPrice() >= minPrice && item.getPrice() <= maxPrice) {
                filteredItems.add(item);
            }   
        }
    return filteredItems;
    }

    public List<T>filterByAvailability(){
        // Filter items by availability (quantity > 0)
        // Return a list of items that are available (quantity > 0)
        List<T> Availability = new ArrayList<>();
        for(T item : items.values()) {
            if(item.getQuantity() > 0) {
                Availability.add(item);
            }   
        }
        return Availability;
        
    }
    
    

}
