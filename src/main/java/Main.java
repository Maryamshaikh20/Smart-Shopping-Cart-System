import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static HashTable hashTable =
        new HashTable(50);

    static BST bst =
        new BST();

    static Graph graph =
        new Graph(50);

    static MaxHeap maxHeap =
        new MaxHeap(50);

    static ShoppingCart cart =
        new ShoppingCart();

    static OrderQueue orderQueue =
        new OrderQueue(50);

    static int orderCounter = 1001;

    public static void main(String[] args) {

        loadProducts();

        int choice;

        do {

            displayMenu();

            System.out.print(
                "Enter your choice: "
            );

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    displayProducts();
                    break;

                case 2:
                    searchProduct();
                    break;

                case 3:
                    addToCart();
                    break;

                case 4:
                    removeFromCart();
                    break;

                case 5:
                    cart.displayCart();
                    break;

                case 6:
                    showRecommendations();
                    break;

                case 7:
                    bst.displaySorted();
                    break;

                case 8:
                    showPopularProducts();
                    break;

                case 9:
                    placeOrder();
                    break;

                case 10:
                    orderQueue.display();
                    break;

                case 11:
                    orderQueue.dequeue();
                    break;

                case 12:
                    searchByBudget();
                    break;

                case 13:
                    hashTable.display();
                    break;

                case 0:
                    System.out.println(
                        "\nThank you for using " +
                        "Smart Shopping System!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice."
                    );
            }

        } while (choice != 0);

        scanner.close();
    }


    static void displayMenu() {

        System.out.println(
            "\n============================================"
        );

        System.out.println(
            "       SMART SHOPPING CART SYSTEM"
        );

        System.out.println(
            "============================================"
        );

        System.out.println(
            "1.  Display All Products"
        );

        System.out.println(
            "2.  Search Product"
        );

        System.out.println(
            "3.  Add Product to Cart"
        );

        System.out.println(
            "4.  Remove Product from Cart"
        );

        System.out.println(
            "5.  View Shopping Cart"
        );

        System.out.println(
            "6.  Get Product Recommendations"
        );

        System.out.println(
            "7.  Products Sorted by Price"
        );

        System.out.println(
            "8.  Show Popular Products"
        );

        System.out.println(
            "9.  Place Order"
        );

        System.out.println(
            "10. View Pending Orders"
        );

        System.out.println(
            "11. Process Next Order"
        );

        System.out.println(
            "12. Search Products by Budget"
        );

        System.out.println(
            "13. Display Hash Table"
        );

        System.out.println(
            "0.  Exit"
        );

        System.out.println(
            "============================================"
        );
    }


    static Product[] products = new Product[15];

    static int productCount = 0;

    static void loadProducts() {

        addProduct(
            new Product(
                101,
                "Laptop",
                "Electronics",
                85000,
                5,
                95
            )
        );

        addProduct(
            new Product(
                102,
                "Wireless Mouse",
                "Electronics",
                2500,
                4,
                150
            )
        );

        addProduct(
            new Product(
                103,
                "Keyboard",
                "Electronics",
                4500,
                4,
                120
            )
        );

        addProduct(
            new Product(
                104,
                "Laptop Bag",
                "Accessories",
                3500,
                5,
                110
            )
        );

        addProduct(
            new Product(
                105,
                "Headphones",
                "Electronics",
                6000,
                4,
                180
            )
        );

        addProduct(
            new Product(
                106,
                "USB Hub",
                "Accessories",
                2200,
                4,
                90
            )
        );

        addProduct(
            new Product(
                107,
                "Webcam",
                "Electronics",
                7500,
                4,
                85
            )
        );

        addProduct(
            new Product(
                108,
                "Cooling Pad",
                "Accessories",
                3000,
                5,
                75
            )
        );

        addProduct(
            new Product(
                109,
                "Smart Watch",
                "Wearable",
                12000,
                4,
                140
            )
        );

        addProduct(
            new Product(
                110,
                "Power Bank",
                "Accessories",
                5000,
                5,
                200
            )
        );


        graph.connectProducts(101, 102);
        graph.connectProducts(101, 103);
        graph.connectProducts(101, 104);
        graph.connectProducts(101, 108);

        graph.connectProducts(102, 103);
        graph.connectProducts(102, 105);

        graph.connectProducts(103, 104);
        graph.connectProducts(103, 105);

        graph.connectProducts(105, 107);
        graph.connectProducts(105, 110);

        graph.connectProducts(109, 110);
        graph.connectProducts(104, 108);
    }

    static void addProduct(Product product) {

        products[productCount] = product;

        productCount++;

        hashTable.insert(product);

        bst.insert(product);

        graph.addProduct(product);

        maxHeap.insert(product);
    }

    static void displayProducts() {

        System.out.println(
            "\n========== ALL PRODUCTS =========="
        );

        for (int i = 0; i < productCount; i++) {

            products[i].display();
        }
    }



    static void searchProduct() {

        System.out.print(
            "Enter Product ID: "
        );

        int id = scanner.nextInt();

        Product product =
            hashTable.search(id);

        if (product != null) {

            System.out.println(
                "\nProduct Found:"
            );

            product.display();

        } else {

            System.out.println(
                "Product not found."
            );
        }
    }



    static void addToCart() {

        System.out.print(
            "Enter Product ID: "
        );

        int id = scanner.nextInt();

        Product product =
            hashTable.search(id);

        if (product != null) {

            cart.addProduct(product);

        } else {

            System.out.println(
                "Product not found."
            );
        }
    }

    static void removeFromCart() {

        System.out.print(
            "Enter Product ID: "
        );

        int id = scanner.nextInt();

        cart.removeProduct(id);
    }



    static void showRecommendations() {

        System.out.print(
            "Enter Product ID: "
        );

        int id = scanner.nextInt();

        graph.recommend(id);
    }



    static void showPopularProducts() {

        maxHeap.displayTopProducts();
    }



    static void placeOrder() {

        if (cart.isEmpty()) {

            System.out.println(
                "Your cart is empty."
            );

            return;
        }

        double total =
            cart.getTotal();

        System.out.println(
            "\nOrder placed successfully!"
        );

        System.out.println(
            "Order ID: " +
            orderCounter
        );

        System.out.println(
            "Total Amount: Rs." +
            total
        );

        Order order =
            new Order(
                orderCounter,
                total
            );

        orderQueue.enqueue(order);

        orderCounter++;

        cart.clearCart();
    }



    static void searchByBudget() {

        System.out.print(
            "Enter maximum budget: Rs."
        );

        double budget =
            scanner.nextDouble();

        bst.productsUnderPrice(budget);
    }
}