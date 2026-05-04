package com.kdelectronics.model;

public class Product {

    private String code;
    private String name;
    private String description;
    private double basePrice;
    private double salePrice;
    private String category;
    private int quantity;
    private boolean active;

    public Product() {}

    public Product(String code, String name, String description,
                   double basePrice, double salePrice, String category, int quantity) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
        this.salePrice = salePrice;
        this.category = category;
        this.quantity = quantity;
        this.active = true;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public double getSalePrice() { return salePrice; }
    public void setSalePrice(double salePrice) { this.salePrice = salePrice; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return "Code: " + code +
               " | Name: " + name +
               " | Category: " + category +
               " | Base: $" + basePrice +
               " | Sale: $" + salePrice +
               " | Qty: " + quantity +
               " | Active: " + active;
    }
}
