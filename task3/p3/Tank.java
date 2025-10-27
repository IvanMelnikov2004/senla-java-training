package task3.p3;

import task3.p3.assembly.IProduct;
import task3.p3.assembly.IProductPart;
import task3.p3.parts.Engine;
import task3.p3.parts.Hull;
import task3.p3.parts.Turret;

public class Tank implements IProduct {
    private Hull hull;
    private Engine engine;
    private Turret turret;

    public Tank(String name) {
        System.out.printf("[Танк] Создана заготовка танка '%s'.\n", name);
    }

    @Override
    public void installFirstPart(IProductPart part) {
        if (!(part instanceof Hull)) {
            throw new IllegalArgumentException("Первая часть должна быть Корпусом.");
        }
        this.hull = (Hull) part;
        System.out.printf("[Сборка] Установлена 1-я часть: %s\n", part.getName());
    }

    @Override
    public void installSecondPart(IProductPart part) {
        if (!(part instanceof Engine)) {
            throw new IllegalArgumentException("Вторая часть должна быть Двигателем.");
        }
        this.engine = (Engine) part;
        System.out.printf("[Сборка] Установлена 2-я часть: %s\n", part.getName());
    }

    @Override
    public void installThirdPart(IProductPart part) {
        if (!(part instanceof Turret)) {
            throw new IllegalArgumentException("Третья часть должна быть Башней.");
        }
        this.turret = (Turret) part;
        System.out.printf("[Сборка] Установлена 3-я часть: %s\n", part.getName());
    }

    public boolean isComplete() {
        return hull != null && engine != null && turret != null;
    }

    @Override
    public String toString() {
        if (isComplete()) {
            return String.format("Танк ГОТОВ: Корпус: %s, Двигатель: %s, Башня: %s",
                    hull.getName(), engine.getName(), turret.getName());
        }
        return "Танк НЕ ЗАВЕРШЕН.";
    }
}