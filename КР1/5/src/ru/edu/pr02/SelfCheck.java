package ru.edu.pr02;

import static ru.edu.pr02.TimesheetAnalyzer.*;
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
        int[] h = parseHours("8;8;8;8;8");
        check("40 часов → +5 ч, 0 длинных дней", total(h)==40 && weeklyOvertime(h)==5 && overtimeDays(h)==0);
        check("9;8;7;10;8 → 2 длинных дня", overtimeDays(parseHours("9;8;7;10;8"))==2);
        check("35 часов → 0 сверх нормы", weeklyOvertime(parseHours("7;7;7;7;7"))==0);
        check("0 и 16 включены, среднее 3,2", average(parseHours("0;0;0;0;16"))==3.2);
        for (String bad : new String[]{"", "8;8;17;8;8", "8;8;8;8;", "1;2;x;4;5", "-1;2;3;4;5", "1;2;3;4;5;6"})
            invalid("Отказ для «" + bad + "»", () -> parseHours(bad));
    }
}
