package com.kdelectronics.ui;

import com.kdelectronics.dao.ProductDAO;
import com.kdelectronics.dao.ProductValidator;
import com.kdelectronics.db.DatabaseConnection;
import com.kdelectronics.model.Product;

import java.util.Scanner;

public class Menu {

    private static ProductDAO dao = new ProductDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        DatabaseConnection.initializeDatabase();

        int option = -1;
        while (option != 0) {
            System.out.println("\n====== KD-Electronics Inventory ======");
            System.out.println("1. Register product");
            System.out.println("2. Search product by code");
            System.out.println("3. Update product");
            System.out.println("4. Deactivate product");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch (option) {
                case 1: registerProduct(); break;
                case 2: searchProduct(); break;
                case 3: updateProduct(); break;
                case 4: deactivateProduct(); break;
                case 0: System.out.println("Goodbye."); break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void registerProduct() {
        System.out.println("\n-- Register Product --");
        Product product = new Product();

        System.out.print("Code (e.g. PROD-001): ");
        product.setCode(scanner.nextLine().trim().toUpperCase());

        System.out.print("Name: ");
        product.setName(scanner.nextLine().trim());

        System.out.print("Description: ");
        product.setDescription(scanner.nextLine().trim());

        System.out.print("Base price: ");
        try {
            product.setBasePrice(Double.parseDouble(scanner.nextLine().trim()));
        } catch (NumberFormatException e) {
            System.out.println("Invalid price.");
            return;
        }

        System.out.print("Sale price: ");
        try {
            product.setSalePrice(Double.parseDouble(scanner.nextLine().trim()));
        } catch (NumberFormatException e) {
            System.out.println("Invalid price.");
            return;
        }

        System.out.print("Category: ");
        product.setCategory(scanner.nextLine().trim());

        System.out.print("Quantity: ");
        try {
            product.setQuantity(Integer.parseInt(scanner.nextLine().trim()));
        } catch (NumberFormatException e) {
            System.out.println("Invalid quantity.");
            return;
        }

        String error = ProductValidator.validate(product);
        if (error != null) {
            System.out.println("Validation error: " + error);
            return;
        }

        if (dao.create(product)) {
            System.out.println("Product registered successfully.");
        } else {
            System.out.println("Could not register product. Code may already exist.");
        }
    }

    private static void searchProduct() {
        System.out.println("\n-- Search Product --");
        System.out.print("Enter product code: ");
        String code = scanner.nextLine().trim().toUpperCase();

        String error = ProductValidator.validateCode(code);
        if (error != null) {
            System.out.println("Validation error: " + error);
            return;
        }

        Product product = dao.findByCode(code);
        if (product != null) {
            System.out.println("\nProduct found:");
            System.out.println("  Code       : " + product.getCode());
            System.out.println("  Name       : " + product.getName());
            System.out.println("  Description: " + product.getDescription());
            System.out.println("  Base price : $" + product.getBasePrice());
            System.out.println("  Sale price : $" + product.getSalePrice());
            System.out.println("  Category   : " + product.getCategory());
            System.out.println("  Quantity   : " + product.getQuantity());
            System.out.println("  Active     : " + product.isActive());
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void updateProduct() {
        System.out.println("\n-- Update Product --");
        System.out.print("Enter code of product to update: ");
        String code = scanner.nextLine().trim().toUpperCase();

        Product existing = dao.findByCode(code);
        if (existing == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println("Leave a field blank to keep current value.");

        System.out.print("Name [" + existing.getName() + "]: ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) existing.setName(name);

        System.out.print("Description [" + existing.getDescription() + "]: ");
        String desc = scanner.nextLine().trim();
        if (!desc.isEmpty()) existing.setDescription(desc);

        System.out.print("Base price [" + existing.getBasePrice() + "]: ");
        String bp = scanner.nextLine().trim();
        if (!bp.isEmpty()) {
            try { existing.setBasePrice(Double.parseDouble(bp)); }
            catch (NumberFormatException e) { System.out.println("Invalid base price, keeping original."); }
        }

        System.out.print("Sale price [" + existing.getSalePrice() + "]: ");
        String sp = scanner.nextLine().trim();
        if (!sp.isEmpty()) {
            try { existing.setSalePrice(Double.parseDouble(sp)); }
            catch (NumberFormatException e) { System.out.println("Invalid sale price, keeping original."); }
        }

        System.out.print("Category [" + existing.getCategory() + "]: ");
        String cat = scanner.nextLine().trim();
        if (!cat.isEmpty()) existing.setCategory(cat);

        System.out.print("Quantity [" + existing.getQuantity() + "]: ");
        String qty = scanner.nextLine().trim();
        if (!qty.isEmpty()) {
            try { existing.setQuantity(Integer.parseInt(qty)); }
            catch (NumberFormatException e) { System.out.println("Invalid quantity, keeping original."); }
        }

        String error = ProductValidator.validate(existing);
        if (error != null) {
            System.out.println("Validation error: " + error);
            return;
        }

        if (dao.update(existing)) {
            System.out.println("Product updated successfully.");
        } else {
            System.out.println("Could not update product.");
        }
    }

    private static void deactivateProduct() {
        System.out.println("\n-- Deactivate Product --");
        System.out.print("Enter code of product to deactivate: ");
        String code = scanner.nextLine().trim().toUpperCase();

        String error = ProductValidator.validateCode(code);
        if (error != null) {
            System.out.println("Validation error: " + error);
            return;
        }

        Product existing = dao.findByCode(code);
        if (existing == null) {
            System.out.println("Product not found.");
            return;
        }
        if (!existing.isActive()) {
            System.out.println("Product is already inactive.");
            return;
        }

        if (dao.deactivate(code)) {
            System.out.println("Product deactivated (logical delete applied).");
        } else {
            System.out.println("Could not deactivate product.");
        }
    }
}
