
package club.model;

public abstract class Membership {

    private final String name;
    private final String id;
    protected int months;

    private static int counter = 0;

    public Membership(String name, int months) {

        if (months < 1 || months > 24) {
            throw new InvalidDurationException(months);
        }

        this.name = name;
        this.months = months;

        counter++;
        this.id = String.format("FC%03d", counter);
    }

    public Membership(String name) {
        this(name, 1);
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return String.format(java.util.Locale.US,
                "%s %s %s %d month(s) Rs. %.2f",
                id, name, type(), months, totalFee());
    }

    public static int getCreated() {
        return counter;
    }
}
