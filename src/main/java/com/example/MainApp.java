package com.example;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert multiple products
        dao.insert(new Product("Laptop", "HP Pavilion", 55000, 10));
        dao.insert(new Product("Mouse", "Wireless mouse", 450, 50));

        // Retrieve by ID
        Product p = dao.get(1);
        System.out.println("Retrieved: " + p.getName());

        // Update product
        p.setPrice(60000);
        dao.update(p);

        // Delete product
        dao.delete(2);

        System.out.println("DONE!");
    }
}
