package task3.p1;

import java.util.Random;

/**
 * Программа выводит 3 случайно сгенерированных трехзначных числа
 * и разницу между числом, получившимся последовательной записью 1-го и 2-го числа,
 * и третьим числом.
 */
public class NumberProcessor {
    private static final Random RANDOM_GENERATOR = new Random();

    private static final int MIN_VALUE = 100;
    private static final int RANGE = 900;
    private static final int COMBINE_MULTIPLIER = 1000;


    private static final String OUTPUT_FORMAT =
            "Случайно сгенерированные числа:\n" +
                    "Число 1: %d\n" +
                    "Число 2: %d\n" +
                    "Число 3: %d\n" +
                    "Число, полученное последовательной записью (1-е и 2-е): %d\n" +
                    "Разница между объединенным числом и 3-м числом: %d";

    public static void main(String[] args) {
        int number1 = generateThreeDigitNumber();
        int number2 = generateThreeDigitNumber();
        int number3 = generateThreeDigitNumber();

        int combinedNumber = (number1 * COMBINE_MULTIPLIER) + number2;

        int difference = combinedNumber - number3;

        String output = String.format(
                OUTPUT_FORMAT,
                number1, number2, number3, combinedNumber, difference
        );

        System.out.println(output);
    }

    /**
     * Генерирует случайное трехзначное число [100, 999].
     * @return случайное число.
     */
    private static int generateThreeDigitNumber() {
        return RANDOM_GENERATOR.nextInt(RANGE) + MIN_VALUE;
    }
}