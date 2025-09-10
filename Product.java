package SS7_ex05;

public class Product {
    // attribute
    private String id;
    private String name;
    private double price;

    // default constructor
    public Product() {
    }

    // method

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayInfo() {
        System.out.printf("ID: %s , Tên: %s, Giá: %,.0fVND\n", id, name, price);
    }
}
