import java.util.Scanner;

public class MultiArrayHomework {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Ввод размера массива ---
        System.out.print("Введите количество строк: ");
        int rows = sc.nextInt();

        System.out.print("Введите количество столбцов: ");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        // --- Ввод значений массива ---
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n=== СУММА ЧЁТНЫХ И НЕЧЁТНЫХ ЭЛЕМЕНТОВ ===");
        sumOddEven(arr);

        System.out.println("\n=== ПОИСК МАКСИМУМА И МИНИМУМА В СТРОКЕ ===");
        System.out.print("Введите индекс строки: ");
        int rowIndex = sc.nextInt();

        findMaxMinInRow(arr, rowIndex);
    }

    // ----------------------------------------------------
    // 1️⃣ Метод для подсчёта суммы чётных и нечётных чисел
    // ----------------------------------------------------
    public static void sumOddEven(int[][] array) {
        int sumEven = 0;
        int sumOdd = 0;

        // Проходим по всем элементам двумерного массива
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {

                // Если число чётное — добавляем в sumEven
                if (array[i][j] % 2 == 0) {
                    sumEven += array[i][j];
                }
                // Если нечётное — добавляем в sumOdd
                else {
                    sumOdd += array[i][j];
                }
            }
        }

        // Вывод результата
        System.out.println("Сумма чётных элементов = " + sumEven);
        System.out.println("Сумма нечётных элементов = " + sumOdd);
    }

    // ----------------------------------------------------
    // 2️⃣ Метод поиска максимума и минимума в указанной строке
    // ----------------------------------------------------
    public static void findMaxMinInRow(int[][] array, int rowIndex) {

        // Проверка на корректность индекса
        if (rowIndex < 0 || rowIndex >= array.length) {
            System.out.println("Ошибка: такой строки не существует!");
            return;
        }

        // Инициализация max и min первым элементом строки
        int max = array[rowIndex][0];
        int min = array[rowIndex][0];

        // Проходим по выбранной строке
        for (int j = 0; j < array[rowIndex].length; j++) {
            if (array[rowIndex][j] > max) {
                max = array[rowIndex][j];
            }
            if (array[rowIndex][j] < min) {
                min = array[rowIndex][j];
            }
        }

        // Вывод результата
        System.out.println("В строке " + rowIndex + ": максимум = " + max + ", минимум = " + min);
    }
}
