# Smart Shopping Cart and Recommendation System

## Project Overview
The Smart Shopping Cart and Recommendation System is a Java-based desktop application developed using JavaFX. It provides a simple shopping environment where users can browse products, search for items, manage a shopping cart, receive product recommendations, and place orders.

The project demonstrates the practical implementation of important Data Structures and Algorithms.

## Features
- Dashboard displaying product, cart, and pending order information
- View all available products
- Search products by name or keyword
- Add products to the shopping cart
- Remove products from the cart
- Calculate the total shopping bill
- Get product recommendations
- Search products according to a budget
- Display popular products based on sales
- Place and process customer orders

## Data Structures Used

| Data Structure | Purpose |
|---|---|
| Hash Table | Fast product searching using product ID |
| Binary Search Tree (BST) | Organizing products by price and budget searching |
| Graph | Finding related products and recommendations |
| Max Heap | Organizing popular products based on sales |
| Linked List | Managing shopping cart items |
| Queue | Managing customer orders |

## Technologies Used
- Java
- JavaFX
- Maven
- Visual Studio Code
- Java Collections Framework

## Project Structure
```
Smart-Shopping-Cart-System/
│
├── pom.xml
│
└── src/
    └── main/
        └── java/
            ├── BST.java
            ├── BSTNode.java
            ├── CartNode.java
            ├── Graph.java
            ├── HashTable.java
            ├── Main.java
            ├── MaxHeap.java
            ├── Order.java
            ├── OrderQueue.java
            ├── Product.java
            ├── ShoppingApp.java
            └── ShoppingCart.java
```

## Requirements
- Java JDK 25
- Apache Maven
- Visual Studio Code (or another Java IDE)

## How to Run the Project

1. Download or clone this repository.
2. Open the project folder in Visual Studio Code.
3. Make sure Java JDK and Maven are installed.
4. Open the terminal in the project directory.
5. Run the following command:

```bash
mvn clean javafx:run
```

The JavaFX desktop application will start.

## Learning Objectives
This project demonstrates how different data structures can be integrated into a practical shopping application. It also provides experience with Java programming, object-oriented concepts, graphical user interfaces, and Maven-based project management.

## Conclusion
The Smart Shopping Cart and Recommendation System combines shopping functionality with data structure concepts in a desktop application. It provides practical experience in designing and implementing an interactive JavaFX application.

---
**Academic Project – Data Structures**

## Application Screenshots

### Dashboard
![Dashboard](screenshots/Dashboard.PNG)

### All Products
![All Products](screenshots/All%20Products.PNG)

### Shopping Cart
![Shopping Cart](screenshots/Shopping%20Cart.PNG)

### Product Recommendations
![Product Recommendations](screenshots/Product%20Recommendations.PNG)
