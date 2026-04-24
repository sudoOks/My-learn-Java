import java.util.Scanner;

public class NumberShift {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Циклический сдвиг чисел");

        int n = isValidInt(input, "Введите количество чисел: ");       
        int[] numbers = new int[n];

        System.out.print("Введите " + n + " целых чисел через пробел: ");
        for (int i = 0; i < n; i++) {
            numbers[i] = isValidInt(input, "");
        }

        int shift = isValidInt(input, "Введите величину сдвига: ");

        int[] newNum = new int[n];
        newNum = swap(n, numbers, shift);

        System.out.print("Результат: ");
        for (int i = 0; i < n; i++) {
            if (i == n - 1) {
                System.out.println(newNum[i]);

            } else {
                System.out.print(newNum[i] + ", ");
            }
        }

        input.close();
    }

    public static int isValidInt(Scanner input, String txt) {
        while(true) {
            if(!txt.isEmpty()) {
                System.out.println(txt);
            }
            String line = input.next();
            if (line.matches("-?\\d+")){
                return Integer.parseInt(line);
            }
            System.out.println("Введите корректное целое число");
        }
    }

    public static int[] swap(int n, int[] numbers, int shift) {
        if (shift < 0) {
            shift += n;
        } 
        for (int i = 0; i < shift + n; i++) {
            int tmp = numbers[0];
            for (int j = 0; j < n-1; j++) {
                numbers[j] = numbers[j + 1];
            } 
            numbers[n-1] = tmp;
        }
        return numbers;
    }
}
