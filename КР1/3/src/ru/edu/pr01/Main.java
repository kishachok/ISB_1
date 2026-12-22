package ru.edu.pr01;

import java.nio.file.*;
import static ru.edu.pr01.OrderCalculator.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var lines = args.length == 0 ? Files.readAllLines(Path.of("data/sample.csv")) : java.util.List.of(args);
        
        for (String line : lines) {
            String[] v = line.split(";", -1);
            try {
                if (args.length == 0 && line == lines.get(0)) continue;
                if (v.length != 3) throw new IllegalArgumentException("Неверное число полей");
                int q = Integer.parseInt(v[0]);
                double price = Double.parseDouble(v[1]), discount = Double.parseDouble(v[2]);
                double due = payable(q, price, discount, 20);
                double base = calculateBase(q, price), net = applyDiscount(base, discount);
                System.out.printf("База %.2f, скидка %.2f, НДС %.2f, сбор %.2f, к оплате %.2f руб.%n",
                    base, base-net, calculateVat(net,20), processingFee(net), due);
            } catch (RuntimeException e) {
                System.out.println(line + " — ошибка: " + e.getMessage());
            }
        }
        
    }
}
