package SS7_ex06;

import java.util.Scanner;

public class SS7_ex06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Category[] categories = new Category[100];
        int count = 0;
        do {
            System.out.println("1. Thêm mới danh mục");
            System.out.println("2. Hiển thị danh sách danh mục");
            System.out.println("3. Cập nhật danh mục");
            System.out.println("4. Xóa danh mục");
            System.out.println("5. Tìm kiếm danh mục theo tên");
            System.out.println("6. Thoát");
            System.out.println("Nhập lựa chọn của bạn :");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    do {
                        categories[count] = new Category();

                        System.out.println("Nhập ID danh mục thứ " + (count + 1) + ":");
                        categories[count].setId(sc.nextLine());
                        System.out.println("Nhập tên danh mục thứ " + (count + 1) + ":");
                        categories[count].setName(sc.nextLine());
                        System.out.println("Nhập mô tả danh mục thứ " + (count + 1) + ":");
                        categories[count].setDescription(sc.nextLine());
                        System.out.println("Sản phẩm đã được thêm.");
                        count++;

                        System.out.println("Bạn có muốn nhập tiếp không ? (y/n)");
                        String cont = sc.nextLine();
                        if (cont.equalsIgnoreCase("n"))
                            break;
                    } while (true);
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("Chưa có sản phẩm nào");
                    } else {
                        for (int i = 0; i < count; i++) {
                            categories[i].displayInfo();
                        }
                    }
                    break;
                case 3:
                    System.out.println("Nhập ID danh mục cần cập nhật ");
                    String updateID = sc.nextLine();
                    boolean foundUpdate = false;
                    for (int i = 0; i < count; i++) {
                        if (categories[i].getId().equals(updateID)) {
                            System.out.println("Nhập tên mới :");
                            categories[i].setName(sc.nextLine());
                            System.out.println("Nhập mô tả mới :");
                            categories[i].setDescription(sc.nextLine());
                            System.out.println("Danh mục đã được cập nhật !");
                            foundUpdate = true;
                            break;
                        }

                    }
                    if (!foundUpdate) {
                        System.err.println("Không tìm thấy danh mục với ID:" + updateID);
                    }
                    break;
                case 4:
                    System.out.println("Nhập ID danh mục cần xóa:");
                    String deleteID = sc.nextLine();
                    boolean foundDelete = false;
                    for (int i = 0; i < count; i++) {
                        if (categories[i].getId().equals(deleteID)) {
                            for (int j = i; j < count - 1; j++) {
                                categories[j] = categories[j + 1];
                            }
                            categories[count - 1] = null;
                            count--;
                            System.out.println("Danh mục đã được xóa !");
                            foundDelete = true;
                            break;
                        }

                    }
                    if (!foundDelete) {
                        System.err.println("Không tìm thấy danh mục với ID :" + deleteID);
                    }
                    break;
                case 5:
                    System.out.println("Nhập tên danh mục cần tìm: ");
                    String keyword = sc.nextLine().toLowerCase();
                    boolean foundKeyword = false;
                    for (int i = 0; i < count; i++) {
                        if (categories[i].getName().toLowerCase().contains(keyword)) {
                            System.out.println("Danh sách danh mục khớp tên :");
                            categories[i].displayInfo();
                            foundKeyword = true;
                        }
                    }
                    if (!foundKeyword) {
                        System.err.println("Không tìm thấy danh mục khớp tên " + keyword + " !");
                    }
                    break;
                case 6:
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}
