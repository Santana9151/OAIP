import java.util.Scanner;
import static java.lang.Math.*;

public class Main {
    public static void main(String[] args) {

        final double A = 2.0, B = 0.5;
        Scanner in = new Scanner(System.in);

        System.out.print("Введите x=");
        double x = in.nextDouble();

        double y = pow(x, 2) * (atan(pow(A * x + B, 2)) - sqrt(abs(pow(x - A, 2) - B)));
        double f = sqrt(abs(A * pow(x, 2) + B + x)) - exp(-A + x) + A * x * log(x + A + 5);
        System.out.printf("При x=%.3f, y=%.2f, F=%.3f\n", x, y, f);
    }
}
