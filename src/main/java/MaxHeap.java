
public class MaxHeap {

    private Product[] heap;
    private int size;

    public MaxHeap(int capacity) {

        heap = new Product[capacity];
        size = 0;
    }

    public void insert(Product product) {

        if (size >= heap.length) {
            return;
        }

        heap[size] = product;

        int current = size;
        size++;

        while (current > 0) {

            int parent = (current - 1) / 2;

            if (heap[parent].sales >= heap[current].sales) {
                break;
            }

            Product temp = heap[parent];
            heap[parent] = heap[current];
            heap[current] = temp;

            current = parent;
        }
    }

    // Returns heap products for JavaFX
    public java.util.List<Product> getTopProducts() {

        java.util.List<Product> result =
                new java.util.ArrayList<>();

        for (int i = 0; i < size; i++) {
            result.add(heap[i]);
        }

        return result;
    }

    // Original console method
    public void displayTopProducts() {

        if (size == 0) {

            System.out.println(
                "No popular products available."
            );

            return;
        }

        System.out.println(
            "\n========== POPULAR PRODUCTS =========="
        );

        for (int i = 0; i < size; i++) {

            System.out.println(
                (i + 1) + ". " +
                heap[i].name +
                " | Sales: " +
                heap[i].sales
            );
        }
    }
}
