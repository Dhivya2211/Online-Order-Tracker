import java.util.*;

class Order {
    private int orderId;
    private String orderName;
    private String customerName;
    private String customerAddress;
    private String status; // current status
    private List<String> statusHistory;

    public Order(int orderId, String orderName, String customerName, String customerAddress) {
        this.orderId = orderId;
        this.orderName = orderName;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.status = "Order Placed";
        this.statusHistory = new ArrayList<>();
        statusHistory.add(status);
    }

    public int getOrderId() {
        return orderId;
    }

    public String getOrderName() {
        return orderName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public String getStatus() {
        return status;
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
        statusHistory.add(newStatus);
    }

    public List<String> getStatusHistory() {
        return statusHistory;
    }

    @Override
    public String toString() {
        return String.format("%-8d | %-15s | %-15s | %-20s | %-15s", 
                             orderId, orderName, customerName, customerAddress, status);
    }
}
