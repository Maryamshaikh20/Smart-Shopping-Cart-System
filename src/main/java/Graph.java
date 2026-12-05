
public class Graph {

    private Product[] products;
    private int[][] adjacency;
    private int count;

    public Graph(int maxProducts) {

        products = new Product[maxProducts];
        adjacency = new int[maxProducts][maxProducts];
        count = 0;
    }

    public void addProduct(Product product) {

        if (count >= products.length) {
            return;
        }

        products[count] = product;
        count++;
    }

    public void connectProducts(int id1, int id2) {

        int index1 = findIndex(id1);
        int index2 = findIndex(id2);

        if (index1 != -1 && index2 != -1) {

            adjacency[index1][index2] = 1;
            adjacency[index2][index1] = 1;
        }
    }

    private int findIndex(int id) {

        for (int i = 0; i < count; i++) {

            if (products[i].id == id) {
                return i;
            }
        }

        return -1;
    }

    // Returns recommended products for JavaFX
    public java.util.List<Product> getRecommendations(int productId) {

        java.util.List<Product> recommendations =
                new java.util.ArrayList<>();

        int index = findIndex(productId);

        if (index == -1) {
            return recommendations;
        }

        for (int i = 0; i < count; i++) {

            if (adjacency[index][i] == 1) {
                recommendations.add(products[i]);
            }
        }

        return recommendations;
    }

    // Original console method
    public void recommend(int productId) {

        int index = findIndex(productId);

        if (index == -1) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println(
            "\n========== RECOMMENDATIONS =========="
        );

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (adjacency[index][i] == 1) {

                System.out.println(
                    "You may also like: " +
                    products[i].name
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No recommendations available."
            );
        }
    }
}
