package task3.p3.steps;

import task3.p3.assembly.ILineStep;
import task3.p3.assembly.IProductPart;
import task3.p3.parts.Hull;

public class HullStep implements ILineStep {
    @Override
    public IProductPart buildProductPart() {
        System.out.println("[Шаг 1: Корпус] Производство корпуса...");
        return new Hull();
    }
}