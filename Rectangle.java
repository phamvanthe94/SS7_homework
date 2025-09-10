package SS7_ex01;

public class Rectangle {
    // Thuộc tính
    private double width;
    private double length;

    // Constructor mặc định
    public Rectangle() {
        this.width = 1;
        this.length = 1;
    }

    // Constructor truyền tham số
    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    // Phương thức tính diện tích
    public double getArea() {
        return width * length;
    }

    // Phương thức tính chu vi
    public double getPerimeter() {
        return 2 * (width + length);
    }

    public void display() {
        System.out.println("Chiều dài : " + length);
        System.out.println("Chiều rộng : " + width);
        System.out.println("Diện tích : " + getArea());
        System.out.println("Chu vi : " + getPerimeter());
    }
}
