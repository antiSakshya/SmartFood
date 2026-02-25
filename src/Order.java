
import java.time.LocalDateTime;

public class Order {
    private String orderID;
    private String customerName;
    private String foodItem;
    private int priority; // 1 = Urgent, 2 = Normal
    private LocalDateTime timestamp;

    public Order(String orderID, String customerName, String foodItem, int priority) {
        this.orderID = orderID;
        this.customerName = customerName;
        this.foodItem = foodItem;
        this.priority = priority;
        this.timestamp = LocalDateTime.now();
    }

    public String getOrderID() { return orderID; }
    public String getCustomerName() { return customerName; }
    public String getFoodItem() { return foodItem; }
    public int getPriority() { return priority; }
    public LocalDateTime getTimestamp() { return timestamp; }
}