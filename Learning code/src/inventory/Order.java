package inventory;

public class Order {
    private Integer orderId;
    private Integer orderDate;
    private Integer quantity;
    
    // Constructor
    public Order(Integer orderId, Integer orderDate, Integer quantity) {
        this.orderId = orderId;
        this.orderDate = orderDate;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }
    
    public int getQuantity() {
    	return quantity;
    }
    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }
    
    public void setQuantity() {
    	this.quantity = quantity;
    }
    
    public Integer getOrderDate() {
    	return orderDate;
    }
	public String toString() {
		return  orderId +  " | " + orderDate + " | " + quantity +  "|";
	}
}