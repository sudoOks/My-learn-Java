import java.util.Scanner;

import static java.lang.Math.abs;

public class MatchInNumbers {
    public static void main (String[] args) {
        System.out.println("Поиск чисел, у которых совпадает первая и последняя цифра");
        System.out.println();
        Scanner input  = new Scanner(System.in);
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
                int[] numbers = new int[n];
                for (int i = 0; i < n; i++) {
                    numbers[i] = input.nextInt();
                }
                int cnt = findCntMatch(n, numbers);
                doPrint(cnt, numbers);
                break;
            } catch (Exception e) {
                System.out.println("Не удалось обработать число. Пожалуйста, попробуйте еще раз");
                input.nextLine();
            }
        }
        input.close();
    }

    public static int findCntMatch(int n, int[] numbers) {
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            String j = Integer.toString(abs(numbers[i]));
            if (j.charAt(0) == j.charAt(j.length()-1)) {
                cnt++;
            }
        }
        return cnt;
    }

    public static void doPrint(int cnt, int [] numbers) {
        if (cnt == 0) {
            System.out.println("Числа, у которых совпадает первая и последняя цифра, не найдены");
        } else {
            int n = numbers.length;
            System.out.print("Найденные числа: ");
            for (int i = 0; i < n; i++) {
                String j = Integer.toString(abs(numbers[i]));
                if (j.charAt(0) == j.charAt(j.length() - 1)) {
                    System.out.print(numbers[i]);
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
