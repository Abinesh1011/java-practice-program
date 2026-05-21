import java.util.Scanner;
public class Grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        int D = sc.nextInt();
        if (a >= 90) {
            System.out.println("pass");
        } else if (B >= 80) {
            System.out.println("pass");
        } else if (C >= 70) {
            System.out.println("pass");
        } else if (D >= 60) {
            System.out.println("pass");
        } else {
            System.out.println("fail");
        }
        sc.close();
    }
}