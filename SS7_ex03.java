package SS7_ex03;

import java.util.Scanner;

public class SS7_ex03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // B1 : Tạo object bằng default constructor
        Person ps1 = new Person();
        Person ps2 = new Person();
        // B2 : Cho người dùng nhập tên người thứ 1
        System.out.println("Hãy nhập vào tên người thứ 1:");
        // B3 : set giá trị người dùng nhập vào là tên của ps1 bằng setter
        ps1.setName(input.nextLine());
        // B4 : Cho người dùng nhập vào tuổi người thứ 1
        System.out.println("Hãy nhập vào tuổi người thứ 1:");
        // B5 : set giá trị người dùng nhập vào
        ps1.setAge(input.nextInt());
        input.nextLine();
        // B6 : Cho người dùng nhập vào tên người  thứ 2
        System.out.println("Hãy nhập vào tên người thứ 2:");
        // B7 : Set giá trị nhập vào của người dùng
        ps2.setName(input.nextLine());
        // B8 : Cho người dùng nhập vào tuổi người thứ 2
        System.out.println("Hãy nhập vào tuổi người thứ 2:");
        // B9 : Set giá trị người dùng nhập vào
        ps2.setAge(input.nextInt());
        // B10 : So sánh tuổi 2 người ai rồi in ra
        if (ps1.getAge() > ps2.getAge()) {
            System.out.printf("Tuổi %s lớn tuổi hơn %s\n", ps1.getName(), ps2.getName());
        } else {
            System.out.printf("Tuổi %s lớn tuổi hơn %s\n", ps2.getName(), ps1.getName());
        }
    }
}