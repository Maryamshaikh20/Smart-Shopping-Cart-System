
import java.util.List;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ShoppingApp extends Application {

    private BorderPane root;

    @Override
    public void start(Stage stage) {

        if (Main.productCount == 0) {
            Main.loadProducts();
        }

        root = new BorderPane();

        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(25));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #172554;");

        Label logo = new Label("SMART SHOP");
        logo.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;"
        );

        Button dashboardBtn = createButton("Dashboard");
        Button productsBtn = createButton("Products");
        Button searchBtn = createButton("Search Products");
        Button cartBtn = createButton("Shopping Cart");
        Button recommendBtn = createButton("Recommendations");
        Button budgetBtn = createButton("Budget Search");
        Button popularBtn = createButton("Popular Products");
        Button ordersBtn = createButton("Orders");

        sidebar.getChildren().addAll(
            logo, dashboardBtn, productsBtn, searchBtn,
            cartBtn, recommendBtn, budgetBtn,
            popularBtn, ordersBtn
        );

        dashboardBtn.setOnAction(e -> showDashboard());
        productsBtn.setOnAction(e -> showProducts());
        searchBtn.setOnAction(e -> showSearchProducts());
        cartBtn.setOnAction(e -> showCart());
        recommendBtn.setOnAction(e -> showRecommendations());
        budgetBtn.setOnAction(e -> showBudgetSearch());
        popularBtn.setOnAction(e -> showPopularProducts());
        ordersBtn.setOnAction(e -> showOrders());

        root.setLeft(sidebar);

        showDashboard();

        Scene scene = new Scene(root, 1100, 700);

        stage.setTitle("Smart Shopping Cart System");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }

    private Button createButton(String name) {

        Button button = new Button(name);

        button.setMaxWidth(Double.MAX_VALUE);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(new Insets(12));

        button.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-cursor: hand;"
        );

        return button;
    }

    private VBox createPage(String title) {

        VBox content = new VBox(18);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #f1f5f9;");

        Label heading = new Label(title);
        heading.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #172554;"
        );

        content.getChildren().add(heading);

        root.setCenter(content);

        return content;
    }

    private VBox createCard(String title, String value) {

        VBox card = new VBox(12);
        card.setPadding(new Insets(20));
        card.setPrefWidth(210);

        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #e2e8f0;" +
            "-fx-border-radius: 12;"
        );

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
            "-fx-font-size: 15px;" +
            "-fx-text-fill: #64748b;"
        );

        Label valueLabel = new Label(value);
        valueLabel.setStyle(
            "-fx-font-size: 27px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #2563eb;"
        );

        card.getChildren().addAll(titleLabel, valueLabel);

        return card;
    }

    private void showDashboard() {

        VBox content = createPage("Dashboard");

        Label welcome = new Label(
            "Welcome to Smart Shopping Cart and Recommendation System!"
        );

        HBox cards = new HBox(15);

        cards.getChildren().addAll(
            createCard("Total Products",
                String.valueOf(Main.productCount)),

            createCard("Cart Items",
                String.valueOf(Main.cart.getItemCount())),

            createCard("Pending Orders",
                String.valueOf(Main.orderQueue.getPendingOrders().size()))
        );

        Label information = new Label(
            "Manage products, search items, shop, get recommendations " +
            "and process customer orders."
        );

        information.setWrapText(true);

        content.getChildren().addAll(welcome, cards, information);
    }

    // Common product table
    private TableView<Product> createProductTable(
            List<Product> products) {

        TableView<Product> table = new TableView<>();

        TableColumn<Product, Integer> idColumn =
            new TableColumn<>("Product ID");
        idColumn.setCellValueFactory(
            new PropertyValueFactory<>("id"));

        TableColumn<Product, String> nameColumn =
            new TableColumn<>("Product Name");
        nameColumn.setCellValueFactory(
            new PropertyValueFactory<>("name"));

        TableColumn<Product, String> categoryColumn =
            new TableColumn<>("Category");
        categoryColumn.setCellValueFactory(
            new PropertyValueFactory<>("category"));

        TableColumn<Product, Double> priceColumn =
            new TableColumn<>("Price");
        priceColumn.setCellValueFactory(
            new PropertyValueFactory<>("price"));

        TableColumn<Product, Integer> ratingColumn =
            new TableColumn<>("Rating");
        ratingColumn.setCellValueFactory(
            new PropertyValueFactory<>("rating"));

        TableColumn<Product, Integer> salesColumn =
            new TableColumn<>("Sales");
        salesColumn.setCellValueFactory(
            new PropertyValueFactory<>("sales"));

        table.getColumns().addAll(
            idColumn, nameColumn, categoryColumn,
            priceColumn, ratingColumn, salesColumn
        );

        ObservableList<Product> data =
            FXCollections.observableArrayList(products);

        table.setItems(data);
        table.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        return table;
    }

    // 1. Products
    private void showProducts() {

        VBox content = createPage("All Products");

        List<Product> products =
            java.util.Arrays.asList(
                java.util.Arrays.copyOf(
                    Main.products, Main.productCount
                )
            );

        TableView<Product> table =
            createProductTable(products);

        Label total = new Label(
            "Total Products: " + Main.productCount
        );

        content.getChildren().addAll(table, total);
        VBox.setVgrow(table, Priority.ALWAYS);
    }

    // 2. Search Products
    private void showSearchProducts() {

        VBox content = createPage("Search Products");

        TextField searchField = new TextField();
        searchField.setPromptText(
            "Enter product name or category..."
        );

        Button searchButton = new Button("Search");
        Button showAllButton = new Button("Show All");

        Label message = new Label();

        TableView<Product> table =
            createProductTable(List.of());

        searchButton.setOnAction(e -> {

            String keyword =
                searchField.getText().trim().toLowerCase();

            ObservableList<Product> results =
                FXCollections.observableArrayList();

            for (int i = 0; i < Main.productCount; i++) {

                Product p = Main.products[i];

                if (p.getName().toLowerCase().contains(keyword)
                    || p.getCategory().toLowerCase().contains(keyword)) {

                    results.add(p);
                }
            }

            table.setItems(results);

            message.setText(
                results.size() + " product(s) found."
            );
        });

        showAllButton.setOnAction(e -> {
            table.setItems(
                FXCollections.observableArrayList(
                    java.util.Arrays.asList(
                        java.util.Arrays.copyOf(
                            Main.products, Main.productCount
                        )
                    )
                )
            );
            message.setText("Showing all products.");
        });

        content.getChildren().addAll(
            searchField, searchButton, showAllButton,
            message, table
        );

        VBox.setVgrow(table, Priority.ALWAYS);
    }

    // 3. Shopping Cart
    private void showCart() {

        VBox content = createPage("Shopping Cart");

        TextField idField = new TextField();
        idField.setPromptText("Enter Product ID");

        Button addButton = new Button("Add to Cart");
        Button removeButton = new Button("Remove Selected");
        Button orderButton = new Button("Place Order");

        Label message = new Label();

        TableView<Product> table =
            createProductTable(Main.cart.getItems());

        Label totalLabel = new Label(
            "Total Bill: Rs. " + Main.cart.getTotal()
        );

        addButton.setOnAction(e -> {

            try {
                int id = Integer.parseInt(idField.getText().trim());

                Product product = Main.hashTable.search(id);

                if (product == null) {
                    message.setText("Product not found!");
                } else {
                    Main.cart.addProduct(product);
                    message.setText(product.name + " added to cart.");
                    showCart();
                }

            } catch (NumberFormatException ex) {
                message.setText("Please enter a valid Product ID.");
            }
        });

        removeButton.setOnAction(e -> {

            Product selected = table.getSelectionModel()
                                    .getSelectedItem();

            if (selected == null) {
                message.setText("Please select a product first.");
                return;
            }

            Main.cart.removeProduct(selected.id);
            showCart();
        });

        orderButton.setOnAction(e -> {

            if (Main.cart.isEmpty()) {
                message.setText("Your cart is empty!");
                return;
            }

            double amount = Main.cart.getTotal();

            Order order = new Order(
                Main.orderCounter, amount
            );

            Main.orderQueue.enqueue(order);
            Main.orderCounter++;

            Main.cart.clearCart();

            showCart();
        });

        content.getChildren().addAll(
            idField, addButton, table,
            removeButton, totalLabel, orderButton, message
        );

        VBox.setVgrow(table, Priority.ALWAYS);
    }

    // 4. Recommendations using Graph
    private void showRecommendations() {

        VBox content = createPage("Product Recommendations");

        TextField idField = new TextField();
        idField.setPromptText("Enter Product ID");

        Button recommendButton =
            new Button("Get Recommendations");

        Label message = new Label();

        TableView<Product> table =
            createProductTable(List.of());

        recommendButton.setOnAction(e -> {

            try {
                int id = Integer.parseInt(idField.getText().trim());

                Product selected = Main.hashTable.search(id);

                if (selected == null) {
                    message.setText("Product not found!");
                    table.getItems().clear();
                    return;
                }

                List<Product> recommendations =
                    Main.graph.getRecommendations(id);

                table.setItems(
                    FXCollections.observableArrayList(
                        recommendations
                    )
                );

                message.setText(
                    "Products related to " + selected.name
                );

            } catch (NumberFormatException ex) {
                message.setText("Enter a valid Product ID.");
            }
        });

        content.getChildren().addAll(
            idField, recommendButton, message, table
        );

        VBox.setVgrow(table, Priority.ALWAYS);
    }

    // 5. Budget Search using BST
    private void showBudgetSearch() {

        VBox content = createPage("Budget Search");

        TextField budgetField = new TextField();
        budgetField.setPromptText("Enter your budget in Rs.");

        Button searchButton = new Button("Find Products");

        Label message = new Label();

        TableView<Product> table =
            createProductTable(List.of());

        searchButton.setOnAction(e -> {

            try {
                double budget = Double.parseDouble(
                    budgetField.getText().trim()
                );

                if (budget < 0) {
                    message.setText("Budget cannot be negative.");
                    return;
                }

                List<Product> results =
                    Main.bst.getProductsUnderPrice(budget);

                table.setItems(
                    FXCollections.observableArrayList(results)
                );

                message.setText(
                    results.size() + " product(s) within your budget."
                );

            } catch (NumberFormatException ex) {
                message.setText("Please enter a valid budget.");
            }
        });

        content.getChildren().addAll(
            budgetField, searchButton, message, table
        );

        VBox.setVgrow(table, Priority.ALWAYS);
    }

    // 6. Popular Products using MaxHeap
    private void showPopularProducts() {

        VBox content = createPage("Popular Products");

        Label description = new Label(
            "Products organized using the MaxHeap data structure."
        );

        TableView<Product> table =
            createProductTable(Main.maxHeap.getTopProducts());

        content.getChildren().addAll(description, table);
        VBox.setVgrow(table, Priority.ALWAYS);
    }

    // 7. Orders using Circular Queue
    private void showOrders() {

        VBox content = createPage("Customer Orders");

        TableView<Order> table = new TableView<>();

        TableColumn<Order, Integer> idColumn =
            new TableColumn<>("Order ID");

        idColumn.setCellValueFactory(
            new PropertyValueFactory<>("orderId")
        );

        TableColumn<Order, Double> amountColumn =
            new TableColumn<>("Total Amount");

        amountColumn.setCellValueFactory(
            new PropertyValueFactory<>("amount")
        );

        table.getColumns().addAll(idColumn, amountColumn);

        table.setItems(
            FXCollections.observableArrayList(
                Main.orderQueue.getPendingOrders()
            )
        );

        table.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        Button processButton =
            new Button("Process Next Order");

        Label message = new Label();

        processButton.setOnAction(e -> {

            if (Main.orderQueue.getPendingOrders().isEmpty()) {
                message.setText("No pending orders.");
                return;
            }

            Main.orderQueue.dequeue();
            showOrders();
        });

        content.getChildren().addAll(
            table, processButton, message
        );

        VBox.setVgrow(table, Priority.ALWAYS);
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
