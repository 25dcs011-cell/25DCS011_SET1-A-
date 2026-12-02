package club.model;

public class BasicMembership extends Membership {
    public BasicMembership(String name, int months) {
        super(name, months);
    }

    public BasicMembership(String name) {
        super(name, 1);
    }

    @Override
    public String type() {
        return "BASIC";
    }

    @Override
    public double monthlyFee() {
        return 1000.00;
    }
}
