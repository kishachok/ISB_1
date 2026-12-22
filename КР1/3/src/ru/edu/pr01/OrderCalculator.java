package ru.edu.pr01;

public class OrderCalculator {
    public static final double FREE_FROM = 35_000, FEE = 500;
    public static boolean isValid(int q, double price, double discount) {
        return q > 0 && q <= 10000 && price > 0 && price <= 5000000 && discount >= 0 && discount <= 30;
    }
    public static double calculateBase(int q, double price) { return q * price; }
    public static double applyDiscount(double base, double percent) { return base * (100 - percent) / 100; }
    public static double calculateVat(double net, double rate) {
        if (!(rate >= 0 && rate <= 100)) throw new IllegalArgumentException("Ставка НДС вне 0–100%");
        return net * rate / 100;
    }
    public static double processingFee(double net) { return net >= FREE_FROM ? 0 : FEE; }
    public static double calculateTotal(int q, double price, double d, double vat) {
        if (!isValid(q, price, d))
            throw new IllegalArgumentException("Количество 1–10000, цена (0; 5000000], скидка 0–30%");
        double net = applyDiscount(calculateBase(q, price), d);
        return net + calculateVat(net, vat);
    }
    public static double payable(int q, double price, double d, double vat) {
        return calculateTotal(q, price, d, vat) + processingFee(applyDiscount(calculateBase(q, price), d));
    }
}
