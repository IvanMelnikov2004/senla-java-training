package task3.p2.warehouse;

/**
 * Базовый класс для всех товаров на складе.
 */
public abstract class Product {
    private final String name;
    private final double weight;

    public Product(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("Товар: %s, Вес: %.1f кг", name, weight);
    }
}