public class GymMembershipPlan extends MembershipPlan implements Freezable {
    private int enteriesPerMonth;
    private boolean saunaAccess;

    public GymMembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autorenew, int enteriesPerMonth, boolean saunaAccess) {
        super(planCode, clientName, months, baseMonthlyFee, autorenew);
        this.enteriesPerMonth = enteriesPerMonth;
        this.saunaAccess = saunaAccess;
    }

    @Override
    public String getPlanType() {
        return "GymMembershipPlan";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double price = getBaseMonthlyFee();
        price += enteriesPerMonth * 4;
        if (saunaAccess) {
            price += 25;
        }
        if (isAutoRenew()) {
            price -= 10;
        }
        return price;
    }

    @Override
    public boolean canFreeze() {
        return getMonths() >=3;
    }
}
