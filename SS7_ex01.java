package SS7_ex01;

public class SS7_ex01 {
    public static void main(String[] args) {
        // Gọi phương thức Rectangle đã tạo
        // Tạo đối tượng  rect1 với Constructor mặc định (không truyền tham số )
        Rectangle rect1 = new Rectangle();
        System.out.println("Hình chữ nhật 1 :");
        // Hiển thị thông tin hình chữ nhật 1
        rect1.display();

        System.out.println();
        // Tạo biến rect2 với Constructor truyền tham số
        Rectangle rect2 = new Rectangle(3.0, 5.0);
        System.out.println("Hình chữ nhật 2 :");
        rect2.display();
        
    }
}
