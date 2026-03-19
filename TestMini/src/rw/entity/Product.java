package rw.entity;

import java.util.Scanner;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private int quantity;
    private String category;

    public Product(String productId, String productName, double price, int quantity, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Product() {}

    public void inputProduct(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã sản phẩm (VD: P001): ");
            this.productId = scanner.nextLine();
            scanner.nextLine();
            if (this.productId == null && this.productId.trim().isEmpty()) {
                System.err.println("Vui lòng nhập lại");
            }
            break;
        }

        while (true) {
            System.out.print("Nhập tên sản phẩm: ");
            this.productName = scanner.nextLine();
            if (this.productName == null && this.productName.trim().isEmpty()) {
                System.err.println("Tên sản phẩm không được để trống!");
            }
            break;
        }

        while (true) {
            System.out.print("Số giá tiền: ");
            try {
                this.price = Double.parseDouble(scanner.nextLine());
                if (this.price < 0)  {
                    System.err.println("Số tiền phải lớn hơn 0!");
                    break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số hợp lệ!");
            }
            break;
        }

        while (true){
            System.out.print("Số lượng tồn kho: ");
            try {
                this.quantity = scanner.nextInt();
                if (this.price < 0)  {
                    System.err.println("Số lượng phải lớn hơn 0!");
                    break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số hợp lệ!");
            }
            break;
        }
    }

    public void displayData() {
        System.out.println("----------Danh sách sản phẩm----------------");
        System.out.println("Id: " + getProductId());
        System.out.println("Tên sản phẩm: " + getProductName());
        System.out.println("Giá: " + getPrice());
        System.out.println("Số lượng kho: " + getQuantity());
        System.out.println("Danh mục sản phẩm: " + getQuantity());
        System.out.println("------------------------------------------");
    }
}