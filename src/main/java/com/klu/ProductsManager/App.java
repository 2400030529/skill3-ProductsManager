package com.klu.ProductsManager;

import com.klu.dao.ProductDao;
import com.klu.entity.Product;

import java.util.List;

public class App {
    public static void main(String[] args) {

        ProductDao dao = new ProductDao();

        // ------------------ ORIGINAL INSERTIONS ------------------
        Product p1 = new Product(); p1.setId(6); p1.setName("Laptop"); p1.setQuantity(10); p1.setPrice(55000);
        Product p2 = new Product(); p2.setId(7); p2.setName("Mobile"); p2.setQuantity(25); p2.setPrice(20000);
        Product p3 = new Product(); p3.setId(8); p3.setName("Keyboard"); p3.setQuantity(50); p3.setPrice(1200);
        Product p4 = new Product(); p4.setId(9); p4.setName("Mouse"); p4.setQuantity(40); p4.setPrice(800);
        Product p5 = new Product(); p5.setId(10); p5.setName("Monitor"); p5.setQuantity(15); p5.setPrice(15000);

        dao.saveProduct(p1);
        dao.saveProduct(p2);
        dao.saveProduct(p3);
        dao.saveProduct(p4);
        dao.saveProduct(p5);

        System.out.println("Products inserted successfully!");

        // ------------------ ORIGINAL FETCH ------------------
        System.out.println("\nAll Products:");
        dao.getAllProducts().forEach(System.out::println);

        // ------------------ EXTENDED HQL TESTS ------------------
        System.out.println("\nProducts sorted by Price Ascending:");
        dao.getProductsByPriceAsc().forEach(System.out::println);

        System.out.println("\nProducts sorted by Price Descending:");
        dao.getProductsByPriceDesc().forEach(System.out::println);

        System.out.println("\nProducts sorted by Quantity Descending:");
        dao.getProductsByQuantityDesc().forEach(System.out::println);

        System.out.println("\nFirst 3 Products (Pagination):");
        dao.getProductsWithPagination(0, 3).forEach(System.out::println);

        System.out.println("\nNext 3 Products (Pagination):");
        dao.getProductsWithPagination(3, 3).forEach(System.out::println);

        System.out.println("\nTotal Products: " + dao.getTotalProductCount());
        System.out.println("Products in Stock (quantity > 0): " + dao.getInStockCount());
        System.out.println("Minimum Price: " + dao.getMinPrice());
        System.out.println("Maximum Price: " + dao.getMaxPrice());

        System.out.println("\nProducts with Price between 1000 and 20000:");
        dao.getProductsByPriceRange(1000, 20000).forEach(System.out::println);

        System.out.println("\nProducts starting with 'M':");
        dao.getProductsStartingWith("M").forEach(System.out::println);

        System.out.println("\nProducts ending with 'e':");
        dao.getProductsEndingWith("e").forEach(System.out::println);

        System.out.println("\nProducts containing 'top':");
        dao.getProductsContaining("top").forEach(System.out::println);

        System.out.println("\nProducts with Name length 5:");
        dao.getProductsByNameLength(5).forEach(System.out::println);

        System.out.println("\nProduct Count Grouped by Name:");
        List<Object[]> groupResults = dao.getProductCountGroupedByName();
        for(Object[] row : groupResults) {
            System.out.println("Name: " + row[0] + ", Count: " + row[1]);
        }
    }
}
