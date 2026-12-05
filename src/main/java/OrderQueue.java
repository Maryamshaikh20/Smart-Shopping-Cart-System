
public class OrderQueue {

    private Order[] queue;
    private int front;
    private int rear;
    private int size;

    public OrderQueue(int capacity) {

        queue = new Order[capacity];

        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(Order order) {

        if (size == queue.length) {

            System.out.println(
                "Order queue is full."
            );

            return;
        }

        rear = (rear + 1) % queue.length;

        queue[rear] = order;
        size++;

        System.out.println(
            "Order " +
            order.orderId +
            " added to processing queue."
        );
    }

    public void dequeue() {

        if (size == 0) {

            System.out.println(
                "No pending orders."
            );

            return;
        }

        Order order = queue[front];

        queue[front] = null;

        front = (front + 1) % queue.length;
        size--;

        System.out.println(
            "\nProcessing Order:"
        );

        order.display();
    }

    // Returns pending orders for JavaFX
    public java.util.List<Order> getPendingOrders() {

        java.util.List<Order> result =
                new java.util.ArrayList<>();

        int index = front;

        for (int i = 0; i < size; i++) {

            result.add(queue[index]);

            index = (index + 1) % queue.length;
        }

        return result;
    }

    // Original console method
    public void display() {

        if (size == 0) {

            System.out.println(
                "No pending orders."
            );

            return;
        }

        System.out.println(
            "\n========== PENDING ORDERS =========="
        );

        int index = front;

        for (int i = 0; i < size; i++) {

            queue[index].display();

            index = (index + 1) % queue.length;
        }
    }
}
