package ru.edu.pr05;

import java.nio.file.*;
import java.time.LocalDate;
public class Main {
    public static void main(String[] args) throws Exception {
        var lines = args.length == 0 ? Files.readAllLines(Path.of("data/sample.csv")) : java.util.List.of(args);
        
        for (String line : lines) {
            String[] v = line.split(";", -1);
            try {
                if (args.length == 0 && line == lines.get(0)) continue;
                if (v.length != 4) throw new IllegalArgumentException("Неверное число полей");
                BusinessTrip t = new BusinessTrip(v[0],LocalDate.parse(v[1]),LocalDate.parse(v[2]));
                for (String action : v[3].split(",")) {
                    String[] a = action.split(":",2);
                    switch (a[0]) {
                        case "SUBMIT" -> t.submit();
                        case "APPROVE" -> t.approve();
                        case "CANCEL" -> t.cancel();
                        case "COMPLETE" -> t.complete(a.length==2 ? LocalDate.parse(a[1]) : LocalDate.now());
                        case "REJECT" -> t.reject(a.length==2 ? a[1] : "");
                        default -> throw new IllegalArgumentException("Неизвестное действие");
                    }
                }
                System.out.println(line + " → " + t.getStatus());
            } catch (RuntimeException e) {
                System.out.println(line + " — ошибка: " + e.getMessage());
            }
        }
        
    }
}
