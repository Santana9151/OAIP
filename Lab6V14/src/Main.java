import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите x = ");
        double x = in.nextDouble();

        double P = 1;
        for (int d = 2; d <= 64; d *= 2) {
            P = P * (x - d + 1) / (x - d);
        }

        System.out.println("P = " + P);
    }
}
// Результат выполнения
// Введите x = 5  P = 1.5299257483814923
// Введите x = 1  P = 0.0