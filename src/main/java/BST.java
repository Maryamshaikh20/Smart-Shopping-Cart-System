
public class BST {

    private BSTNode root;

    public void insert(Product product) {
        root = insertRecursive(root, product);
    }

    private BSTNode insertRecursive(
            BSTNode node,
            Product product) {

        if (node == null) {
            return new BSTNode(product);
        }

        if (product.price < node.product.price) {

            node.left =
                insertRecursive(node.left, product);

        } else {

            node.right =
                insertRecursive(node.right, product);
        }

        return node;
    }

    // Returns sorted products within budget for JavaFX
    public java.util.List<Product> getProductsUnderPrice(
            double price) {

        java.util.List<Product> result =
                new java.util.ArrayList<>();

        collectUnderPrice(root, price, result);

        return result;
    }

    private void collectUnderPrice(
            BSTNode node,
            double price,
            java.util.List<Product> result) {

        if (node == null) {
            return;
        }

        collectUnderPrice(node.left, price, result);

        if (node.product.price <= price) {
            result.add(node.product);
        }

        collectUnderPrice(node.right, price, result);
    }

    // Original console method
    public void displaySorted() {

        System.out.println(
            "\n========== PRODUCTS BY PRICE =========="
        );

        inorder(root);
    }

    private void inorder(BSTNode node) {

        if (node != null) {

            inorder(node.left);

            System.out.println(
                node.product.name +
                " - Rs." +
                node.product.price
            );

            inorder(node.right);
        }
    }

    // Original console method
    public void productsUnderPrice(double price) {

        System.out.println(
            "\nProducts under Rs." + price + ":"
        );

        searchPrice(root, price);
    }

    private void searchPrice(
            BSTNode node,
            double price) {

        if (node == null) {
            return;
        }

        searchPrice(node.left, price);

        if (node.product.price <= price) {
            node.product.display();
        }

        searchPrice(node.right, price);
    }
}
