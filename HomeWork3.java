package kz.kaznu.abay;

public class HomeWork3 {

    public static void main(String[] args) {
        // Задание 1 - Сумма положительных элементов
        int[][] testArray1 = {
                {1, -2, 3},
                {-4, 5, -6},
                {7, -8, 9}
        };
        System.out.println("1. Сумма положительных элементов: " + sumOfPositiveElements(testArray1));

        // Задание 2 - Печать квадрата
        System.out.println("Квадрат 4x4:");
        printSquare(4);

        // Задание 3 - Поиск максимального элемента
        int[][] testArray3 = {
                {1, 5, 3},
                {9, 2, 8},
                {4, 7, 6}
        };
        System.out.println("Максимальный элемент: " + findMax(testArray3));

        // Задание 4 - Сумма второй строки
        int[][] testArray5 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("Сумма второй строки: " + sumOfSecondRow(testArray5));

        // Задание 5 - Отсутствующая вторая строкой
        int[][] testArray6 = {{1, 2}};
        System.out.println("Сумма второй строки (массив с одной строкой): " + sumOfSecondRow(testArray6));
    }

    // Вспомогательный метод для печати массива
    public static void printArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }

    // 1. Сумма положительных элементов двумерного массива
    public static int sumOfPositiveElements(int[][] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > 0) {
                    sum += array[i][j];
                }
            }
        }
        return sum;
    }

    // 2. Печать квадрата из символов *
    public static void printSquare(int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }


    // 3. Поиск максимального элемента массива
    public static int findMax(int[][] array) {
        if (array.length == 0 || array[0].length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        int max = array[0][0];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > max) {
                    max = array[i][j];
                }
            }
        }
        return max;
    }

    // 4. Сумма элементов второй строки
    public static int sumOfSecondRow(int[][] array) {
        if (array.length < 2) {
            return -1;
        }

        int sum = 0;
        for (int j = 0; j < array[1].length; j++) {
            sum += array[1][j];
        }
        return sum;
    }
}


