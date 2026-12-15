import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите a: ");
        double a = in.nextDouble();

        System.out.print("Введите b: ");
        double b = in.nextDouble();

        double X;

        if (a > b) {
            X = a / b + 1;
        } else if (a == b) {
            X = -2;
        } else {
            X = (a - b) / a;
        }

        System.out.println("X = " + X);
    }
}
// Результаты выполнения
// Ввод: a = 6, b = 2 Вывод: X = 4.0
// Ввод: a = 4, b = 4 Вывод: X = -2.0
// Ввод: a = 2, b = 5 Вывод: X = -1.5