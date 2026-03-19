package rw.business;

import rw.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class WarehouseBusiness {
    private List<Product> productList = new ArrayList<>();
    private static WarehouseBusiness instance;

    private WarehouseBusiness() {}

    public static WarehouseBusiness getInstance() {
        if (instance == null) {
            instance = new WarehouseBusiness();
        }
        return instance;
    }

    public void displayAll() {
        if (productList.isEmpty()) {
            System.err.println("Danh sách rỗng");
            return;
        }
        productList.forEach(Product::displayData);
    }

    public boolean addProduct(Product t) {
        boolean exists = productList.stream()
                .anyMatch(item -> item.getProductId().equals(t.getProductId()));
        if (exists) {
            return false;
        }
        productList.add(t);
        return true;
    }

    public boolean deleteProduct(String id) {
        return productList.removeIf(t -> t.getProductId().equalsIgnoreCase(id));
    }

    public List<Product> findByName(String name) {
        return productList.stream()
                .filter(t -> t.getProductName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}