package rw.presentation;

import rw.business.WarehouseBusiness;
import rw.entity.Product;

import java.util.Scanner;

public class WareManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WarehouseBusiness business = WarehouseBusiness.getInstance();
        do {
        System.out.println("""
                    ---------- QUẢN LÝ KHO HÀNG ----------
                    1.Hiển thị sản phẩm
                    2.Thêm mới sản phẩm
                    3.Cập nhật thông tin sản phẩm mới
                    4.Xóa sản phẩm theo mã
                    5.Tìm kiếm sản phẩm theo tên
                    6.Cảnh báo sản phẩm sắp hết hàng
                    7.Sắp xê sản phẩm theo giá tăng dần
                    8.Thoát
                    Lựa chọn của bạn:
                    """);
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    business.displayAll();
                    break;
                case 2:
                    do {
                        Product p = new Product();
                        p.inputProduct(sc);
                        if (business.addProduct(p)) {
                            System.out.println("Thêm thành công!");
                        } else {
                            System.err.println("Mã sản phẩm đã tồn tại!");
                        }
                        System.out.print("Bạn có muốn tiếp tục thêm không? (Y/N): ");
                    } while (sc.nextLine().equalsIgnoreCase("Y"));
                    break;
                case 3:
                    break;
                case 4:
                    System.out.print("Nhập mã sản phẩm cần xóa: ");
                    if (business.deleteProduct(sc.nextLine())){
                        System.out.println("Đã xóa!");
                    } else {
                        System.err.println("Mã sản phẩm không tồn tại!");
                    }
                    break;
                case 5:
                    System.out.print("Nhập tên tìm kiếm: ");
                    var result = business.findByName(sc.nextLine());
                    if (result.isEmpty()) {
                        System.err.println("Không tìm thấy!");
                    } else {
                        result.forEach(Product::displayData);
                    }
                    break;
                case 6:
                    System.err.println("Cảnh báo sắp hết hàng ");

                    break;
                case 7:
                    break;
                case 8:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.err.println("Vui lòng nhập lại");
            }
        } while (true);
    }
}