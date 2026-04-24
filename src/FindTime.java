import java.util.Scanner;

public class FindTime {
    public static void main (String[] args) {
        System.out.println("Нахождение часов, минут и секунд");
        int sec = readSeconds();
        String txt = findHMS(sec);
        doPrint(txt);
    }

    public static int readSeconds(){
        Scanner input = new Scanner(System.in);
        int sec;
        while(true) {
            try {
                System.out.print("Введите секунды: ");
                sec = input.nextInt();
                if(sec < 0) {
                    System.out.println("Неправильное время");
                } else {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Не удалось обработать число. Пожалуйста, попробуйте еще раз");
                input.nextLine();
            }
        }
        input.close();
        return sec;
    }

    public static String findHMS(int sec) {
        int h = sec / 3600;
        int m = (sec - (h * 3600)) / 60;
        int s = sec - (h * 3600) - (m*60);      
        String txt = String.format("%02d:%02d:%02d", h, m, s);
        return txt;
    }

    public static void doPrint(String txt) {
        System.out.println(txt);
    }
}