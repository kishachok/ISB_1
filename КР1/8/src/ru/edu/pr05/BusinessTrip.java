package ru.edu.pr05;

import java.time.*;
import static ru.edu.pr05.TripStatus.*;

public class BusinessTrip {
    private final String id;
    private final LocalDate start, end;
    private TripStatus status = DRAFT;
    private String rejectionReason;
    public static final int MAX_DAYS = 35, MIN_REASON = 10;
    public BusinessTrip(String id, LocalDate start, LocalDate end) {
        if (id == null || id.isBlank() || start == null || end == null)
            throw new IllegalArgumentException("Укажите код и обе даты");
        long days = end.toEpochDay() - start.toEpochDay();
        if (days < 0 || days > MAX_DAYS) throw new IllegalArgumentException("Разность дат вне 0–35 суток");
        this.id = id;
        this.start = start;
        this.end = end;
    }
    private void require(TripStatus... allowed) {
        for (TripStatus value : allowed) if (value == status) return;
        throw new IllegalStateException("Переход из " + status + " запрещён");
    }
    public void submit() { require(DRAFT); status = SUBMITTED; }
    public void approve() { require(SUBMITTED); status = APPROVED; }
    public void reject(String reason) {
        require(SUBMITTED);
        if (reason == null || reason.strip().length() < MIN_REASON)
            throw new IllegalArgumentException("Причина короче 10 символов");
        rejectionReason = reason.strip();
        status = REJECTED;
    }
    public void cancel() { require(DRAFT, SUBMITTED, APPROVED); status = CANCELLED; }
    public void complete(LocalDate today) {
        require(APPROVED);
        if (today == null || !today.isAfter(end)) throw new IllegalArgumentException("Срок ещё не истёк");
        status = COMPLETED;
    }
    public TripStatus getStatus() { return status; }
    public String getRejectionReason() { return rejectionReason; }
}
