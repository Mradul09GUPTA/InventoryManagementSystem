package InventoryManagementSystem;

public class Order implements Comparable<Order> {

    private String orderId;
    private boolean isExpress;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public boolean isExpress() {
        return isExpress;
    }

    public void setExpress(boolean isExpress) {
        this.isExpress = isExpress;
    }

    public Order(String orderId, boolean isExpress) {
        this.orderId = orderId;
        this.isExpress = isExpress;
    }

    @Override
    public int compareTo(Order o) {
        // Compare orders based on their express status
        // If both orders are express or both are not express, they are considered equal
        // If this order is express and the other is not, this order comes first
        // If this order is not express and the other is, the other order comes first
        // This allows sorting orders based on their express delivery status
       
        if (this.isExpress == o.isExpress) {
            return 0;// Both orders are equal in terms of express status
        }
        return this.isExpress ? -1 : 1;// This order is express, so it comes before the other order
        // If this order is not express, it comes after the other order
        // This way, express orders will be prioritized in sorting
    }

}
