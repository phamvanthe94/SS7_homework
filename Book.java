package SS7_ex02;

public class Book {
    // Thuộc tính (attribute)
    private String title;
    private String author;
    private double price;

    // Constructor
    public Book() {
    }

    // Phương thức (Method)

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.err.println("Giá sản phẩm phải lớn hơn 0 !!");
        }
    }

    public void display() {
        System.out.println("Tên sách : " + title);
        System.out.println("Tác giả : " + author);
        System.out.printf("Giá : %, .0fVND\n", price);
    }

}
