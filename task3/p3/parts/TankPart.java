package task3.p3.parts;

import task3.p3.assembly.IProductPart;

/**
 * Абстрактный базовый класс для частей танка.
 */
public abstract class TankPart implements IProductPart {
    private final String name;

    public TankPart(String name) {
        this.name = name;
        System.out.printf("  [Part] Создана часть: %s\n", name);
    }

    @Override
    public String getName() {
        return name;
    }
}