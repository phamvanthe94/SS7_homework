package SS7_ex02;

import java.util.Scanner;

public class SS7_ex02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Tạo đối tượng book1
        Book book1 = new Book();
        // Cho người dùng nhập vào tên sách
        System.out.println("Nhập vào tên sách :");
        book1.setTitle(input.nextLine());
        // Cho người dùng nhập vào tên tác giả
        System.out.println("Nhập vào tên tác giả :");
        book1.setAuthor(input.nextLine());
        // Cho người dùng nhập vào giá sách
        System.out.println("Nhập vào giá sách:");
        book1.setPrice(input.nextDouble());
        // Hiển thị thông tin
        book1.display();
        // Thay đổi giá
        book1.setPrice(300000);
        System.out.printf("Giá mới : %, .0fVND\n", book1.getPrice());
        // Giá không hợp lệ
        book1.setPrice(-100000);
    }
}
