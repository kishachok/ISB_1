package ru.edu.pr04;

public class SelfCheck {
    static void check(String label, boolean ok) {
        if (!ok) throw new AssertionError(label);
        System.out.println("PASS  " + label);
    }
    static void invalid(String label, Runnable action) {
        try { action.run(); }
        catch (IllegalArgumentException | IllegalStateException e) {
            check(label, true);
            return;
        }
        throw new AssertionError(label);
    }
    public static void main(String[] args) {
        Order o = new OrderService().createOrder(new Employee("E6", "Коровкин Егор Николаевич"));
        Product p = new Product("P1","Mouse",1000);
        check("Цена 1000", p.getPrice()==1000);
        invalid("Цена 0", () -> new Product("X","Test",0));
        invalid("Пустой заказ", o::confirm);
        invalid("Количество 0", () -> o.addProduct(p,0));
        o.addProduct(p,100);
        check("Отдельная строка 100", o.total()==100000);
        o.removeProduct("P1");
        check("Удаление по коду", o.total()==0);
        o.addProduct(p,1);
        o.getItems().get(0).increase(2);
        check("Изменение копии изолировано", o.total()==1000);
        o.addProduct(p,34);
        check("1 + 34 → одна строка", o.getItems().size()==1 && o.total()==35000);
        invalid("35 + 1 отклонено", () -> o.addProduct(p,1));
        check("Сумма сохранена", o.total()==35000);
        o.confirm();
        invalid("Удаление после confirm", () -> o.removeProduct("P1"));
        invalid("Добавление после confirm", () -> o.addProduct(p,1));
    }
}
