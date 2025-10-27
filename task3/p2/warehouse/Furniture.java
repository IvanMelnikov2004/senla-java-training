package task3.p2.warehouse;

public class Furniture extends Product {
    private String material;

    public Furniture(String name, double weight, String material) {
        super(name, weight);
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Материал: %s", material);
    }
}