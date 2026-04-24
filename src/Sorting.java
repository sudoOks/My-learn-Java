import java.util.Locale;
import java.util.Scanner;

public class Sorting {
    public static void main (String[] args) {
        System.out.println("Сортировка массива");
        System.out.println();
        Scanner input  = new Scanner(System.in);
        input.useLocale(Locale.US);
        while (true) {
            try {
                System.out.print("Введите количество чисел: ");
                int n = input.nextInt();
                if (n <= 0) {
                    System.out.println("Ошибка ввода. Количество чисел  <= 0");
                    input.nextLine();
                    continue;
                }
                System.out.print("Введите числа: ");
                double[] numbers = new double[n];
                for (int i = 0; i < n; i++) {
                    numbers[i] = input.nextDouble();
                }
                double [] sortedArray = sorting(n, numbers);
                doPrint(n, sortedArray);
                break;
            } catch (Exception e) {
                System.out.println("Не удалось обработать число. Пожалуйста, попробуйте еще раз");
                input.nextLine();
            }
        }
        input.close();
    }

    public static double [] sorting(int n, double[] numbers) {
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (numbers[i] > numbers[j]) {
                    double tmp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = tmp;
                }
            }
        }
        return numbers;
    }

    public static void doPrint(int n, double[] numbers) {
        System.out.print("Отсортированный массив: ");
        for (int i = 0; i < n; i++) {
            System.out.print(numbers[i]);
            System.out.print(" ");
        }
        System.out.println();
    }
}
