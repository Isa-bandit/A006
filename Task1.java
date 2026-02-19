import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   // сколько чисел будет
        int count = 0;          // счетчик квадратов

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();   // читаем число

            if (num >= 0) {   // отрицательные не могут быть квадратами
                int root = (int) Math.sqrt(num);

                if (root * root == num) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }
}
