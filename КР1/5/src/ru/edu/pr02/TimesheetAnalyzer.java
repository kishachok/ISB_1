package ru.edu.pr02;

public class TimesheetAnalyzer {
    public static final int WEEK = 35, DAY = 8, DAYS = 5;
    public static int[] parseHours(String line) {
        if (line == null) throw new IllegalArgumentException("Отсутствует табель, позиция 1");
        String[] parts = line.split(";", -1);
        if (parts.length != DAYS)
            throw new IllegalArgumentException("Ожидалось 5 полей, проверьте позицию " + (Math.min(parts.length, DAYS)+1));
        int[] hours = new int[DAYS];
        int i = 0;
        while (i < DAYS) {
            try {
                hours[i] = Integer.parseInt(parts[i].strip());
                if (hours[i] < 0 || hours[i] > 16) throw new NumberFormatException();
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Позиция " + (i+1) + ": требуется целое число 0–16");
            }
            i++;
        }
        return hours;
    }
    public static int total(int[] hours) {
        int sum = 0;
        for (int h : hours) sum += h;
        return sum;
    }
    public static double average(int[] hours) { return (double) total(hours) / hours.length; }
    public static int overtimeDays(int[] hours) {
        int count = 0;
        for (int h : hours) if (h > DAY) count++;
        return count;
    }
    public static int weeklyOvertime(int[] hours) { return Math.max(0, total(hours) - WEEK); }
}
