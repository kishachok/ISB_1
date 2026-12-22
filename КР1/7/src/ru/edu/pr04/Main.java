package ru.edu.pr04;

import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var lines = args.length == 0 ? Files.readAllLines(Path.of("data/sample.csv")) : java.util.List.of(args);
        Order o = new OrderService().createOrder(new Employee("E6", "Коровкин Егор Николаевич"));
        for (String line : lines) {
            String[] v = line.split(";", -1);
            try {
                if (args.length == 0 && line == lines.get(0)) continue;
                if (v.length != 4) throw new IllegalArgumentException("Неверное число полей");
                o.addProduct(new Product(v[0],v[1],Double.parseDouble(v[2])),Integer.parseInt(v[3]));
                System.out.printf("%s → позиций %d, сумма %.2f руб.%n",line,o.getItems().size(),o.total());
            } catch (RuntimeException e) {
                System.out.println(line + " — ошибка: " + e.getMessage());
            }
        }
        if (!o.getItems().isEmpty()) {
            o.confirm();
            System.out.println(o.getStatus());
        }
    }
}
