package ru.edu.pr03;

import static ru.edu.pr03.ApprovalRoute.*;

public class ApprovalRouter {
    public static final long FINANCE_LIMIT = 500_000L;
    public static final long FAST_LIMIT = FINANCE_LIMIT * (100 - 35) / 100;
    public ApprovalRoute route(long amount, boolean urgent, RiskLevel risk, boolean personal) {
        if (amount < 0 || risk == null) throw new IllegalArgumentException("Проверьте сумму и риск");
        if (personal) return SECURITY_REVIEW;
        if (risk == RiskLevel.HIGH) return DIRECTOR_REVIEW;
        if (amount >= FINANCE_LIMIT) return FINANCE_REVIEW;
        if (urgent && amount < FAST_LIMIT) return FAST_TRACK;
        return STANDARD;
    }
    static boolean flag(String text) {
        return switch (text) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new IllegalArgumentException("Ожидается true или false");
        };
    }
}
