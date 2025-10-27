package task3.p2;

import task3.p2.warehouse.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Главный класс для демонстрации Задания 2: Склад и Иерархия товаров.
 */
public class Main {
    public static void main(String[] args) {
        testSmallWarehouse();
        System.out.println("\n" + "=".repeat(50) + "\n");
        testExactFitWarehouse();
        System.out.println("\n" + "=".repeat(50) + "\n");
        testLargeWarehouse();
    }

    private static void testSmallWarehouse() {
        System.out.println("ТЕСТ 1: Маленький склад (емкость 10 кг)");
        Warehouse warehouse = new Warehouse(10);

        List<Product> goodsToAdd = List.of(
                new ElectronicProduct("Ноутбук", 2.5, 24),
                new Furniture("Стул", 4.0, "дерево"),
                new FoodProduct("Яблоки", 5.2, 10),
                new ElectronicProduct("Телевизор", 15.7, 36),
                new Furniture("Стол", 25.3, "металл")
        );

        addProductsWithLogging(warehouse, goodsToAdd);
        printWarehouseStatus(warehouse);
    }

    private static void testExactFitWarehouse() {
        System.out.println("ТЕСТ 2: Точное заполнение (емкость 20 кг)");
        Warehouse warehouse = new Warehouse(20);

        List<Product> goodsToAdd = List.of(
                new ElectronicProduct("Ноутбук", 2.5, 24),
                new Furniture("Стул", 4.0, "дерево"),
                new FoodProduct("Яблоки", 5.2, 10),
                new ElectronicProduct("Телевизор", 8.3, 36)
        );

        addProductsWithLogging(warehouse, goodsToAdd);
        printWarehouseStatus(warehouse);
    }

    private static void testLargeWarehouse() {
        System.out.println("ТЕСТ 3: Большой склад (емкость 100 кг)");
        Warehouse warehouse = new Warehouse(100);

        List<Product> goodsToAdd = List.of(
                new ElectronicProduct("Ноутбук", 2.5, 24),
                new Furniture("Стул", 4.0, "дерево"),
                new FoodProduct("Яблоки", 5.2, 10),
                new ElectronicProduct("Телевизор", 15.7, 36),
                new Furniture("Стол", 25.3, "металл"),
                new FoodProduct("Молоко", 1.0, 7),
                new ElectronicProduct("Смартфон", 0.3, 12),
                new Furniture("Шкаф", 50.0, "дерево"),
                new FoodProduct("Хлеб", 0.5, 3),
                new ElectronicProduct("Холодильник", 45.0, 60)
        );

        addProductsWithLogging(warehouse, goodsToAdd);
        printWarehouseStatus(warehouse);
    }

    private static void addProductsWithLogging(Warehouse warehouse, List<Product> products) {
        for (Product product : products) {
            boolean added = warehouse.addGood(product);
            if (added) {
                System.out.printf("✓ Добавлен: %s (%.1f кг)\n", product.getName(), product.getWeight());
            } else {
                System.out.printf("✗ НЕ добавлен: %s (%.1f кг) - недостаточно места\n",
                        product.getName(), product.getWeight());
            }
        }
    }

    private static void printWarehouseStatus(Warehouse warehouse) {
        System.out.println("\n--- Статус склада ---");
        System.out.printf("Вместимость: %.1f кг\n", warehouse.getMaxCapacity());
        System.out.printf("Текущий вес: %.1f кг\n", warehouse.getCurrentWeight());
        System.out.printf("Свободно: %.1f кг\n", warehouse.getAvailableCapacity());
        System.out.printf("Количество товаров: %d\n", warehouse.getProductsCount());

        if (warehouse.getProductsCount() > 0) {
            System.out.println("\nТовары на складе:");
            for (Product product : warehouse.getProducts()) {
                String type = getProductType(product);
                System.out.printf("  - %s (%s, %.1f кг)\n", product.getName(), type, product.getWeight());
            }
        }
    }

    private static String getProductType(Product product) {
        if (product instanceof ElectronicProduct) return "Электроника";
        if (product instanceof Furniture) return "Мебель";
        if (product instanceof FoodProduct) return "Продукты";
        return "Неизвестный тип";
    }
}