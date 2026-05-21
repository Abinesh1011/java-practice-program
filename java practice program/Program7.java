import java.util.Scanner;
public class Program7 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a first number: ");
        int a = sc.nextInt();
        System.out.println("Enter a second number: ");
        int b = sc.nextInt();
        if (a>b){
            System.out.println("a is greater than b");
        }
        else if (a<b){
            System.out.println("b is greater than a");
        }
        else {
            System.out.println("a and b are equal");
        }
    }
}
