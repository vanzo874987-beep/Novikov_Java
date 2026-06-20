import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // === ЗАДАНИЕ 1 ===
        System.out.println("=== ЗАДАНИЕ 1 ===");
        System.out.print("Введите целое число a: ");
        int a = scanner.nextInt();

        System.out.print("Введите целое число b: ");
        int b = scanner.nextInt();

        if (a > b) {
            System.out.println("Результат сравнения: a > b");
        } else if (a < b) {
            System.out.println("Результат сравнения: a < b");
        } else {
            System.out.println("Результат сравнения: a = b");
        }

        System.out.println("Сложение (a + b) = " + (a + b));
        System.out.println("Вычитание (a - b) = " + (a - b));
        System.out.println("Умножение (a * b) = " + (a * b));

        if (b != 0) {
            double divisionResult = (double) a / b;
            System.out.println("Деление (a / b) = " + divisionResult);
        } else {
            System.out.println("Деление (a / b) = Ошибка! Деление на ноль невозможно.");
        }

        scanner.nextLine(); 

        // === ЗАДАНИЕ 2 ===
        System.out.println("\n=== ЗАДАНИЕ 2 ===");
        System.out.print("Введите первую строку (str1): ");
        String str1 = scanner.nextLine();

        System.out.print("Введите вторую строку (str2): ");
        String str2 = scanner.nextLine();

        if (str1.equals(str2)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }

        // === ЗАДАНИЕ 3 ===
        System.out.println("\n=== ЗАДАНИЕ 3 ===");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.print("Чётные числа из массива: ");

        for (int number : numbers) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }
        }
        System.out.println();
    }
}
