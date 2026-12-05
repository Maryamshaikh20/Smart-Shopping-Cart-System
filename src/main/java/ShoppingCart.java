
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private CartNode head;

    public ShoppingCart() {
        head = null;
    }

    public void addProduct(Product product) {

        CartNode newNode = new CartNode(product);

        if (head == null) {
            head = newNode;
        } else {
            CartNode current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        System.out.println(product.name + " added to cart.");
    }

    public void removeProduct(int id) {

        if (head == null) {
            return;
        }

        if (head.product.id == id) {
            head = head.next;
            return;
        }

        CartNode current = head;

        while (current.next != null) {
            if (current.next.product.id == id) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    public List<Product> getItems() {

        List<Product> items = new ArrayList<>();
        CartNode current = head;

        while (current != null) {
            items.add(current.product);
            current = current.next;
        }

        return items;
    }

    public int getItemCount() {
        int count = 0;
        CartNode current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }

    public double getTotal() {

        double total = 0;
        CartNode current = head;

        while (current != null) {
            total += current.product.price;
            current = current.next;
        }

        return total;
    }

    public void displayCart() {

        for (Product product : getItems()) {
            product.display();
        }

        System.out.println("Total Price: Rs." + getTotal());
    }

    public void clearCart() {
        head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
