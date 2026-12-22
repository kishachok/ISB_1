package ru.edu.pr03;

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
        ApprovalRouter r = new ApprovalRouter();
        check("10000 | да | LOW | да → SECURITY_REVIEW", r.route(10000, true, RiskLevel.LOW, true) == ApprovalRoute.SECURITY_REVIEW);
        check("500001 | да | HIGH | да → SECURITY_REVIEW", r.route(500001, true, RiskLevel.HIGH, true) == ApprovalRoute.SECURITY_REVIEW);
        check("500000 | да | HIGH | нет → DIRECTOR_REVIEW", r.route(500000, true, RiskLevel.HIGH, false) == ApprovalRoute.DIRECTOR_REVIEW);
        check("499999 | да | LOW | нет → STANDARD", r.route(499999, true, RiskLevel.LOW, false) == ApprovalRoute.STANDARD);
        check("500000 | нет | LOW | нет → FINANCE_REVIEW", r.route(500000, false, RiskLevel.LOW, false) == ApprovalRoute.FINANCE_REVIEW);
        check("500001 | да | MEDIUM | нет → FINANCE_REVIEW", r.route(500001, true, RiskLevel.MEDIUM, false) == ApprovalRoute.FINANCE_REVIEW);
        check("324999 | да | LOW | нет → FAST_TRACK", r.route(324999, true, RiskLevel.LOW, false) == ApprovalRoute.FAST_TRACK);
        check("325000 | да | LOW | нет → STANDARD", r.route(325000, true, RiskLevel.LOW, false) == ApprovalRoute.STANDARD);
        check("10000 | нет | MEDIUM | нет → STANDARD", r.route(10000, false, RiskLevel.MEDIUM, false) == ApprovalRoute.STANDARD);
        invalid("Отрицательная сумма", () -> r.route(-1,false,RiskLevel.LOW,false));
    }
}
