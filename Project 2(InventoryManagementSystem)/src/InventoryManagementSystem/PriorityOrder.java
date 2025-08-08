package InventoryManagementSystem;

import java.util.PriorityQueue;

public class PriorityOrder {
    PriorityQueue<Order> priorityQueue;

    public PriorityOrder() {
        // Initialize the priority queue
        // This queue will hold orders and process them based on their priority
        // The Order class should implement Comparable to define the priority order
        priorityQueue = new PriorityQueue<>();
    }

    public void addOrder(Order order) {
        // Add an order to the priority queue
        // The order will be processed based on its priority
        // The Order class should implement Comparable to define the priority order
        priorityQueue.offer(order);
    }

    public Order processNextOrder() {
        // Process the next order in the priority queue
        // This will return the order with the highest priority (lowest value in terms of compareTo)
        // If the queue is empty, it will return null
        // This method can be used to retrieve and process the next order in line
        if (priorityQueue.isEmpty()) {
            return null; // No orders to process
        }
        // Poll the priority queue to get and remove the order with the highest priority
        return priorityQueue.poll();
    }

    public boolean isEmpty() {
        // Check if the priority queue is empty
        // This can be used to determine if there are any orders to process
        // If the queue is empty, it will return true; otherwise, it will return false
        return priorityQueue.isEmpty();
    }

    public int size() {
        // Return the number of orders in the priority queue        
        // This can be used to get the count of pending orders
        // It will return the size of the priority queue
        return priorityQueue.size();
    }

    
}
