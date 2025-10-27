package task3.p3.steps;

import task3.p3.assembly.ILineStep;
import task3.p3.assembly.IProductPart;
import task3.p3.parts.Engine;

public class EngineStep implements ILineStep {
    @Override
    public IProductPart buildProductPart() {
        System.out.println("[Шаг 2: Двигатель] Производство двигателя...");
        return new Engine();
    }
}