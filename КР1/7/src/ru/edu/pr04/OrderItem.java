package ru.edu.pr04;

public final class OrderItem {
    private final Product product;
    private int quantity;
    public static final int MERGE_LIMIT = 35;
    public OrderItem(Product product, int quantity) {
        if (product == null || quantity < 1 || quantity > 100)
            throw new IllegalArgumentException("Нужны товар и количество 1–100");
        this.product = product;
        this.quantity = quantity;
    }
    public void increase(int delta) {
        if (delta <= 0 || delta > MERGE_LIMIT - quantity)
            throw new IllegalArgumentException("После объединения допустимо до 35 шт.");
        quantity += delta;
    }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getLineTotal() { return product.getPrice() * quantity; }
}
