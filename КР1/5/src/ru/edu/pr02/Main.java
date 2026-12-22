package ru.edu.pr02;

import java.nio.file.*;
import static ru.edu.pr02.TimesheetAnalyzer.*;
public class Main {
    public static void main(String[] args) throws Exception {
        var lines = args.length == 0 ? Files.readAllLines(Path.of("data/sample.csv")) : java.util.List.of(args);
        
        for (String line : lines) {
            String[] v = line.split(";", -1);
            try {
                
                int[] h = parseHours(line);
                System.out.printf("%s → всего %d ч, среднее %.2f ч, дней сверх нормы %d, за неделю +%d ч%n",
                    line, total(h), average(h), overtimeDays(h), weeklyOvertime(h));
            } catch (RuntimeException e) {
                System.out.println(line + " — ошибка: " + e.getMessage());
            }
        }
        
    }
}
