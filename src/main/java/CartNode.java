public class CartNode {

    Product product;
    CartNode next;

    public CartNode(Product product) {
        this.product = product;
        this.next = null;
    }
}