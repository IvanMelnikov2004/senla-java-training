package task3.p3;

import task3.p3.assembly.IAssemblyLine;
import task3.p3.assembly.ILineStep;
import task3.p3.assembly.IProduct;
import task3.p3.assembly.IProductPart;

public class TankAssemblyLine implements IAssemblyLine {
    private final ILineStep hullStep;
    private final ILineStep engineStep;
    private final ILineStep turretStep;


    public TankAssemblyLine(ILineStep hullStep, ILineStep engineStep, ILineStep turretStep) {
        this.hullStep = hullStep;
        this.engineStep = engineStep;
        this.turretStep = turretStep;
        System.out.println("[Линия] Сборочная линия инициализирована с 3-мя шагами.");
    }

    @Override
    public IProduct assembleProduct(IProduct product) {
        System.out.println("\n--- НАЧАЛО СБОРКИ ПРОДУКТА ---");

        // 1. Получение и установка первой части (Корпус)
        IProductPart part1 = hullStep.buildProductPart();
        product.installFirstPart(part1);

        // 2. Получение и установка второй части (Двигатель)
        IProductPart part2 = engineStep.buildProductPart();
        product.installSecondPart(part2);

        // 3. Получение и установка третьей части (Башня)
        IProductPart part3 = turretStep.buildProductPart();
        product.installThirdPart(part3);

        System.out.println("--- СБОРКА ЗАВЕРШЕНА ---\n");
        return product;
    }
}
