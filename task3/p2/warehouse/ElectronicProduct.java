package task3.p2.warehouse;

public class ElectronicProduct extends Product {
    private final int warrantyMonths;

    public ElectronicProduct(String name, double weight, int warrantyMonths) {
        super(name, weight);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }
}