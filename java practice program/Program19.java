import java.util.Scanner;
public class Program19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double base = sc.nextDouble();
        int power = sc.nextInt();
        double result = 1;
        if (power < 0) {
            base = 1 / base;
            power = -power;
        }
        while (power > 0) {
            result = result * base;
            power--;
        }
        System.out.println(result);
    }
}