package SS7_ex04;

import java.util.Scanner;

public class SS7_ex04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // B1: Tạo mảng student lưu thông tin của các students
        Student[] students = new Student[4];
        students[0] = new Student("Thế", 30, "A1", 9.0);
        students[1] = new Student("Phương", 30, "A1", 10.0);
        students[2] = new Student("Khánh", 29, "A1", 8.0);
        students[3] = new Student("Lan", 29, "A2", 7.0);

        // B2: Cho người dùng nhập giá trị min
        System.out.println("Nhập vào giá trị min:");
        double min = Double.parseDouble(sc.nextLine());

        // B3 : Cho người dùng nhập giá trị max
        System.out.println("Nhập vào giá trị max :");
        double max = Double.parseDouble(sc.nextLine());

        System.out.printf("Sinh viên có điểm từ %.1f đến %.1f là :\n", min, max);

        // Dùng vòng lặp for để lặp các giá trị phù hợp trong khoảng min - max
        // In ra những students phù hợp
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAvgScore() >= min && students[i].getAvgScore() <= max) {
                students[i].displayInfo();
            }
        }
    }
}
