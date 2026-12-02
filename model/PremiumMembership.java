package club.model;

public class PremiumMembership extends Membership implements Freezeable {
    private int frozenDays;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        super(name, 1);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    public double monthlyFee() {
        return 2500.00;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (days < 0) {
            throw new FreezeLimitException(MAX_FREEZE_DAYS - frozenDays);
        }
        if (frozenDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(MAX_FREEZE_DAYS - frozenDays);
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }

    @Override
    public double totalFee() {
        double normalTotal = super.totalFee();
        if (getMonths() >= 6) {
            return normalTotal - (normalTotal * 0.10);
        }
        return normalTotal;
    }
}
