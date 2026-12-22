package ru.edu.pr03;

import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var lines = args.length == 0 ? Files.readAllLines(Path.of("data/sample.csv")) : java.util.List.of(args);
        
        for (String line : lines) {
            String[] v = line.split(";", -1);
            try {
                if (args.length == 0 && line == lines.get(0)) continue;
                if (v.length != 4) throw new IllegalArgumentException("Неверное число полей");
                System.out.println(line + " → " + new ApprovalRouter().route(Long.parseLong(v[0]),
                    ApprovalRouter.flag(v[1]), RiskLevel.valueOf(v[2]), ApprovalRouter.flag(v[3])));
            } catch (RuntimeException e) {
                System.out.println(line + " — ошибка: " + e.getMessage());
            }
        }
        
    }
}
