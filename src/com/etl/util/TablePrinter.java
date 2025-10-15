package com.etl.util;

import com.etl.model.UserRecord;
import com.etl.model.Product;

import java.util.List;

public class TablePrinter {

    public static void printUsers(List<UserRecord> users) {
        System.out.println("-------------------------------------------------------------");
        System.out.printf("| %-5s | %-20s | %-25s | %-15s |\n", "ID", "Name", "Email", "City");
        System.out.println("-------------------------------------------------------------");
        for (UserRecord u : users) {
            System.out.printf("| %-5d | %-20s | %-25s | %-15s |\n",
                    u.getId(), u.getName(), u.getEmail(), u.getAddress().getCity());
        }
        System.out.println("-------------------------------------------------------------");
    }

    public static void printProducts(List<Product> products) {
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("| %-10s | %-20s | %-15s | %-10s | %-5s |\n",
                "ProductId", "ProductName", "Category", "Price", "Stock");
        System.out.println("--------------------------------------------------------------------------");
        for (Product p : products) {
            System.out.printf("| %-10d | %-20s | %-15s | %-10.2f | %-5d |\n",
                    p.getProductId(), p.getProductName(), p.getCategory(), p.getPrice(), p.getStock());
        }
        System.out.println("--------------------------------------------------------------------------");
    }
}
