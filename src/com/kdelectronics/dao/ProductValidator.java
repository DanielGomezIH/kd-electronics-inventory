package com.kdelectronics.dao;

import com.kdelectronics.model.Product;

public class ProductValidator {

    public static String validate(Product product) {
        if (product.getCode() == null || product.getCode().trim().isEmpty()) {
            return "Product code cannot be empty.";
        }
        if (!product.getCode().matches("[A-Z0-9\\-]{3,10}")) {
            return "Product code must be 3-10 characters (uppercase letters, numbers, hyphens).";
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            return "Product name cannot be empty.";
        }
        if (product.getBasePrice() <= 0) {
            return "Base price must be greater than zero.";
        }
        if (product.getSalePrice() <= 0) {
            return "Sale price must be greater than zero.";
        }
        if (product.getSalePrice() < product.getBasePrice()) {
            return "Sale price cannot be less than base price.";
        }
        if (product.getQuantity() < 0) {
            return "Quantity cannot be negative.";
        }
        if (product.getCategory() == null || product.getCategory().trim().isEmpty()) {
            return "Category cannot be empty.";
        }
        return null;
    }

    public static String validateCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            return "Code cannot be empty.";
        }
        if (!code.matches("[A-Z0-9\\-]{3,10}")) {
            return "Code must be 3-10 characters (uppercase letters, numbers, hyphens).";
        }
        return null;
    }
}
