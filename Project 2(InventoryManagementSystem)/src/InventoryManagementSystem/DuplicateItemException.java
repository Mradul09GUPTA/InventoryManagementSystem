package InventoryManagementSystem;

public class DuplicateItemException  extends Exception {
    // Constructor that takes a message as a parameter
    // This message can be used to provide more information about the exception
    // For example, you can use it to indicate that an item with the same ID already exists in the inventory
    // This is a custom exception that you need to define
    // For example: 
    // throw new DuplicateItemException("Item " + item.getId() + " already exists");
    // You can also add more constructors or methods if needed
    // For example, you can add a constructor that takes a cause as a parameter
    // or a method that returns the item that caused the exception  
    public DuplicateItemException(String message) {
        super(message);
    }   
}
