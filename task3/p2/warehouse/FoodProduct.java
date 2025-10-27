package task3.p2.warehouse;

public class FoodProduct extends Product {
    private int expirationDays;

    public FoodProduct(String name, double weight, int expirationDays) {
        super(name, weight);
        this.expirationDays = expirationDays;
    }

    public int getExpirationDays() {
        return expirationDays;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Срок годности: %d дней", expirationDays);
    }
}