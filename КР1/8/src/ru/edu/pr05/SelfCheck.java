package ru.edu.pr05;

import java.time.LocalDate;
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
        LocalDate d = LocalDate.of(2026,1,1);
        invalid("Пустой код", () -> new BusinessTrip("",d,d));
        invalid("Конец раньше начала", () -> new BusinessTrip("T",d,d.minusDays(1)));
        invalid("36 суток", () -> new BusinessTrip("T",d,d.plusDays(36)));
        BusinessTrip t = new BusinessTrip("T",d,d.plusDays(35));
        check("35 суток допустимы", t.getStatus()==TripStatus.DRAFT);
        invalid("Одобрение черновика", t::approve);
        t.submit();
        t.approve();
        invalid("Завершение в день окончания", () -> t.complete(d.plusDays(35)));
        t.complete(d.plusDays(36));
        check("Следующий день → COMPLETED", t.getStatus()==TripStatus.COMPLETED);
        invalid("Отмена завершённой", t::cancel);
        BusinessTrip r = new BusinessTrip("R",d,d);
        r.submit();
        invalid("Причина из 9 символов", () -> r.reject("123456789"));
        r.reject("Нет оплаты");
        check("10 символов → REJECTED", r.getStatus()==TripStatus.REJECTED);
        for (int i=0;i<3;i++) {
            BusinessTrip c = new BusinessTrip("C",d,d);
            if (i>0) c.submit();
            if (i>1) c.approve();
            TripStatus old = c.getStatus();
            c.cancel();
            check("Отмена из "+old,c.getStatus()==TripStatus.CANCELLED);
        }
    }
}
