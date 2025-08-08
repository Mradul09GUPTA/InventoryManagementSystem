package InventoryManagementSystem;

public class InvalidQuantityException extends Exception {
    // Constructor that takes a message as a parameter
    // This message can be used to provide more information about the exception
    // For example, you can use it to indicate that the quantity is invalid 
    // This is a custom exception that you need to define
    // For example:
    // throw new InvalidQuantityException("Quantity is less than equal to zero which is invalid");
    // You can also add more constructors or methods if needed
    // For example, you can add a constructor that takes a cause as a parameter
    // or a method that returns the item that caused the exception
    
    InvalidQuantityException(String message){
        super(message);
}
}