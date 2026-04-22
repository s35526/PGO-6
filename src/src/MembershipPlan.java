public abstract class MembershipPlan implements Billable {
    protected String planCode;
    protected String clientName;
    protected int months;
    protected double baseMonthlyFee;
    protected boolean autoRenew;

    public MembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }
    public String getPlanCode() {
        return planCode;
    }
    public String getClientName() {
        return clientName;
    }
    public int getMonths() {
        return months;
    }
    public double getBaseMonthlyFee() {
        return baseMonthlyFee;
    }
    public boolean isAutoRenew() {
        return autoRenew;
    }

    public abstract String getPlanType();

    @Override
    public abstract double calculateMonthlyNetPrice();

    @Override
    public double calculateMonthlyGrossPrice() {
        return calculateMonthlyNetPrice() * 1.23;
    }

    public double calculateTotalNetPrice() {
        return calculateMonthlyNetPrice() * months;
    }
    public final void printSummary() {
        System.out.println("--- Podsumowanie Planu ---");
        System.out.println("Klient: " + clientName);
        System.out.println("Kod planu: " + planCode);
        System.out.println("Typ planu: " + getPlanType());
        System.out.println("Czas trwania: " + months);
        System.out.println("Miesięczna cena Netto: " + calculateMonthlyNetPrice());
        System.out.println("Miesięczna cena Brutto: " + calculateMonthlyGrossPrice());
        System.out.println("Pełna cena Netto: " + calculateTotalNetPrice());
    }
    @Override
    public String toString() {
        return String.format("MembershipPlan [Kod: " + planCode + ", Klient: " + clientName + ", Opłata: " + baseMonthlyFee + " PLN");
    }
}
