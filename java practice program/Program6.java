import java.util.Scanner;
public class Program6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number1: ");
        int a = sc.nextInt();
        System.out.println("Enter a number2: ");
        int b = sc.nextInt();
        a=a+b;
        b=b-a;
        a=a-b;
        System.out.println("After swapping: ");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
    
}
