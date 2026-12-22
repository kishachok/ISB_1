package ru.edu.pr04;

import java.util.*;

public class Order {
    private final Employee employee;
    private final Map<String, OrderItem> items = new LinkedHashMap<>();
    private OrderStatus status = OrderStatus.DRAFT;

    public Order(Employee employee) { this.employee = Objects.requireNonNull(employee); }
    private void requireDraft() {
        if (status != OrderStatus.DRAFT) throw new IllegalStateException("Заказ подтверждён");
    }
    public void addProduct(Product product, int quantity) {
        requireDraft();
        OrderItem incoming = new OrderItem(product, quantity);
        OrderItem old = items.get(product.getId());
        if (old == null) items.put(product.getId(), incoming);
        else {
            if (old.getProduct().getPrice() != product.getPrice() ||
                    !old.getProduct().getName().equals(product.getName()))
                throw new IllegalArgumentException("Конфликт данных по коду товара");
            old.increase(quantity);
        }
    }
    public void removeProduct(String id) {
        requireDraft();
        if (items.remove(id) == null) throw new IllegalArgumentException("Позиция не найдена");
    }
    public double total() {
        double sum = 0;
        for (OrderItem item : items.values()) sum += item.getLineTotal();
        return sum;
    }
    public void confirm() {
        requireDraft();
        if (items.isEmpty()) throw new IllegalStateException("Пустой заказ");
        status = OrderStatus.CONFIRMED;
    }
    public List<OrderItem> getItems() {
        List<OrderItem> copy = new ArrayList<>();
        for (OrderItem i : items.values()) copy.add(new OrderItem(i.getProduct(), i.getQuantity()));
        return List.copyOf(copy);
    }
    public OrderStatus getStatus() { return status; }
}
