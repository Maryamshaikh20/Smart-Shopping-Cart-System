
public class Order {

    int orderId;
    double amount;

    public Order(int orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public void display() {
        System.out.println(
            "Order ID: " + orderId +
            " | Amount: Rs." + amount
        );
    }
}
