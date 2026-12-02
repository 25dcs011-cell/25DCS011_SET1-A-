package club.model;

public abstract class Membership {
    private static int nextId = 1;

    private final String id;
    private final String name;
    private final int months;

    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(months);
        }
        this.id = String.format("FC%03d", nextId++);
        this.name = name;
        this.months = months;
    }

    public abstract String type();

    public abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return String.format("%s  %s  %s %d month(s)  Rs. %.2f",
                id, name, type().toUpperCase(), months, totalFee());
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    public static int getCreated() {
        return nextId - 1;
    }
}
