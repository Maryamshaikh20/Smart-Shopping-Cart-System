public class HashTable {

    private Product[] table;
    private int size;

    public HashTable(int size) {

        this.size = size;
        table = new Product[size];
    }

    private int hash(int id) {
        return id % size;
    }

    public void insert(Product product) {

        int index = hash(product.id);

        while (table[index] != null) {
            index = (index + 1) % size;
        }

        table[index] = product;
    }

    public Product search(int id) {

        int index = hash(id);
        int start = index;

        while (table[index] != null) {

            if (table[index].id == id) {
                return table[index];
            }

            index = (index + 1) % size;

            if (index == start) {
                break;
            }
        }

        return null;
    }

    public void display() {

        System.out.println("\n========== PRODUCT HASH TABLE ==========");

        for (int i = 0; i < size; i++) {

            if (table[i] != null) {
                System.out.println(
                    "[" + i + "] " +
                    table[i].name +
                    " (ID: " + table[i].id + ")"
                );
            }
        }
    }
}