import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FilterRows {
    public static void main (String[] args) {
        System.out.println("Фильтрация строк");
        System.out.println();
        Scanner input  = new Scanner(System.in);
        int n = 0;

        while (true) {
            try {
                System.out.print("Введите количество строк: ");
                n = input.nextInt();
                break;
            } catch (Exception e) {
                System.out.println("Не удалось обработать число. Пожалуйста, попробуйте еще раз");
                input.nextLine();
            }
        }

        System.out.println("Введите строки: ");
        List<String> txt = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            txt.add(input.nextLine());
        }

        System.out.print("Введите подстроку: ");
        String filter = input.nextLine();

        List<String> result = new ArrayList<>();
        for(String i : txt) {
            if(i.contains(filter)) {
                result.add(i);
            }
        }

        if (result.size() == 0) {
            System.out.println("Совпадений не найдено");
        } else {
            for (String i : result) {
                System.out.print(i.toString());
                if(i == result.get(result.size()-1)) {
                    System.out.println();
                } else {
                    System.out.print(", ");
                }
            }
        }

        input.close();
    }
}
