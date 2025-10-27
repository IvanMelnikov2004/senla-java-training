package task3.p2.warehouse;

import java.util.ArrayList;
import java.util.List;

public class Warehouse {
    private final double maxCapacity;
    private double currentWeight;
    private final List<Product> products;

    public Warehouse(double maxCapacity) {
        this.maxCapacity = maxCapacity;
        this.products = new ArrayList<>();
    }

    public boolean addGood(Product product) {
        if (currentWeight + product.getWeight() <= maxCapacity) {
            products.add(product);
            currentWeight += product.getWeight();
            return true;
        }
        return false;
    }

    public double getCurrentWeight() {
        return currentWeight;
    }

    public int getProductsCount() {
        return products.size();
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public double getMaxCapacity() {
        return maxCapacity;
    }

    public double getAvailableCapacity() {
        return maxCapacity - currentWeight;
    }
}