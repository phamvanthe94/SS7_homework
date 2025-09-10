package SS7_ex05;

import java.util.Scanner;

public class SS7_ex05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] products = new Product[100];
        int count = 0;
        do {
            System.out.println("1: Thêm mới sản phẩm");
            System.out.println("2: Hiển thị danh sách sản phẩm");
            System.out.println("3: Cập nhật sản phẩm");
            System.out.println("4: Xóa sản phẩm");
            System.out.println("5: Thoát");
            System.out.println("Hãy nhập lựa chọn của bạn :");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    do {
                        products[count] = new Product();
                        System.out.println("Nhập ID sản phẩm thứ " + (count + 1) + ":");
                        products[count].setId(sc.nextLine());
                        System.out.println("Nhập tên sản phẩm thứ " + (count + 1) + ":");
                        products[count].setName(sc.nextLine());
                        System.out.println("Nhập giá sản phẩm thứ " + (count + 1) + ":");
                        products[count].setPrice(sc.nextDouble());
                        sc.nextLine();
                        if (products[count].getPrice() > 0) {
                            System.out.println("Sản phẩm đã được thêm.");
                            count++;
                        } else {
                            System.err.println("Giá sản phẩm không được âm !");
                        }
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
                            products[i].displayInfo();
                        }
                    }
                    break;
                case 3:
                    System.out.println("Nhập ID sản phẩm cần cập nhật ");
                    String updateID = sc.nextLine();
                    boolean foundUpdate = false;
                    for (int i = 0; i < count; i++) {
                        if (products[i].getId().equals(updateID)) {
                            System.out.println("Nhập tên mới :");
                            products[i].setName(sc.nextLine());
                            System.out.println("Nhập giá mới :");
                            products[i].setPrice(Double.parseDouble(sc.nextLine()));
                            System.out.println("Sản phẩm đã được cập nhật !");
                            foundUpdate = true;
                            break;
                        }

                    }
                    if (!foundUpdate) {
                        System.err.println("Không tìm thấy sản phẩm với ID:" + updateID);
                    }
                    break;
                case 4:
                    System.out.println("Nhập ID sản phẩm cần xóa:");
                    String deleteID = sc.nextLine();
                    boolean foundDelete = false;
                    for (int i = 0; i < count; i++) {
                        if (products[i].getId().equals(deleteID)) {
                            for (int j = i; j < count - 1; j++) {
                                products[j] = products[j + 1];
                            }
                            products[count - 1] = null;
                            count--;
                            System.out.println("Sản phẩm đã được xóa !");
                            foundDelete = true;
                            break;
                        }

                    }
                    if (!foundDelete) {
                        System.err.println("Không tìm thấy sản phẩm với ID :" + deleteID);
                    }
                    break;
                case 5:
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}
