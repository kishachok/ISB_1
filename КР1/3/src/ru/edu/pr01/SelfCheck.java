package ru.edu.pr01;

import static ru.edu.pr01.OrderCalculator.*;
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
        check("2 × 100, скидка 10%, НДС 20% → 216 без сбора", calculateBase(2,100)==200 && calculateTotal(2,100,10,20)==216);
        check("34 999,99 → сбор 500", processingFee(34999.99)==500);
        check("50 000 − 30% → 35 000, к оплате 42 000", payable(1,50000,30,20)==42000);
        check("35 001 → бесплатно", processingFee(35001)==0);
        check("Верхние границы допустимы", isValid(10000,5000000,30));
        check("0 и 10 001 единиц недопустимы", !isValid(0,1,0) && !isValid(10001,1,0));
        check("Цена 0 и 5 000 001 недопустима", !isValid(1,0,0) && !isValid(1,5000001,0));
        invalid("Скидка 31% отклонена", () -> payable(1,100,31,20));
    }
}
