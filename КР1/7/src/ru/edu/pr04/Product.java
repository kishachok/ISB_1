package ru.edu.pr04;

public class Product {
    private final String id; private final String name; private final double price;
    public Product(String id, String name, double price) {
        if (id == null || id.isBlank() || name == null || name.isBlank() || !Double.isFinite(price) || price <= 0)
            throw new IllegalArgumentException("Нужны код, название и положительная цена");
        this.id=id.strip(); this.name=name; this.price=price;
    }
    public String getId() { return id; } public String getName() { return name; } public double getPrice() { return price; }
}
