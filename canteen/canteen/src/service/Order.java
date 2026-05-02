package service;

public class Order {
    private int orderId;
    private String studentName;
    private int foodId;
    private String foodName;
    private int qty;
    private int totalAmount;
    private String paymentMode;
    private String upiId;
    private String pickupCode;
    private boolean delivered;

    public Order(int orderId, String studentName, int foodId, String foodName,
                 int qty, int totalAmount, String paymentMode, String upiId, String pickupCode) {
        this.orderId = orderId;
        this.studentName = studentName;
        this.foodId = foodId;
        this.foodName = foodName;
        this.qty = qty;
        this.totalAmount = totalAmount;
        this.paymentMode = paymentMode;
        this.upiId = upiId;
        this.pickupCode = pickupCode;
        this.delivered = false;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getStudentName() {
        return studentName;
    }

    public int getFoodId() {
        return foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getQty() {
        return qty;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public String getUpiId() {
        return upiId;
    }

    public String getPickupCode() {
        return pickupCode;
    }

    public boolean isDelivered() {
        return delivered;
    }

    public void setDelivered(boolean delivered) {
        this.delivered = delivered;
    }
}