package task3.p3.steps;

import task3.p3.assembly.ILineStep;
import task3.p3.assembly.IProductPart;
import task3.p3.parts.Turret;

public class TurretStep implements ILineStep {
    @Override
    public IProductPart buildProductPart() {
        System.out.println("[Шаг 3: Башня] Производство башни...");
        return new Turret();
    }
}