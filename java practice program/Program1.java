import java.util.Scanner;
public class Program1 {
    public static void main(String[] args) {
        checkEvenWithoutModulo();
    }
    static void checkEvenWithoutModulo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if ((n & 1) == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
        sc.close();
    }
}
