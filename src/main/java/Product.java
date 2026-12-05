
public class Product {

    int id;
    String name;
    String category;
    double price;
    int rating;
    int sales;

    public Product(int id, String name, String category,
                   double price, int rating, int sales) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.rating = rating;
        this.sales = sales;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getRating() {
        return rating;
    }

    public int getSales() {
        return sales;
    }

    public void display() {

        System.out.println(
            "ID: " + id +
            " | Name: " + name +
            " | Category: " + category +
            " | Price: Rs." + price +
            " | Rating: " + rating + "/5" +
            " | Sales: " + sales
        );
    }
}
