package task3.p3;

import task3.p3.assembly.IAssemblyLine;
import task3.p3.assembly.IProduct;
import task3.p3.steps.EngineStep;
import task3.p3.steps.HullStep;
import task3.p3.steps.TurretStep;

/**
 * Проверочный класс, который конструирует линию и тестирует сборку танка.
 */
public class MainTest {
    public static void main(String[] args) {
        System.out.println("====== ТЕСТ СБОРОЧНОЙ ЛИНИИ ТАНКА ======");

        // 1. Инициализация шагов линии
        HullStep hullStep = new HullStep();
        EngineStep engineStep = new EngineStep();
        TurretStep turretStep = new TurretStep();

        // 2. Сборка линии
        IAssemblyLine tankLine = new TankAssemblyLine(hullStep, engineStep, turretStep);

        // 3. Создание заготовки продукта
        IProduct unfinishedTank = new Tank("Т-90 'Black Eagle'");

        // 4. Запуск сборки
        IProduct finishedTank = tankLine.assembleProduct(unfinishedTank);

        // 5. Вывод результата
        System.out.println("====== РЕЗУЛЬТАТ СБОРКИ ======");
        System.out.println("Собранный продукт: " + finishedTank);
    }
}