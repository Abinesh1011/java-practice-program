import java.util.Scanner;
public class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a first number:");
        int a = sc.nextInt();
        System.out.println("Enter a second number:");
        int b = sc.nextInt();
        System.out.println("Enter your choice 1,2,3,4:");
        int choice = sc.nextInt();
        switch(choice) {
            case 1 :
                System.out.println("Addition: " + (a+b));
                break;
            case 2 :
                System.out.println("Subtraction: " + (a-b));
                break;
            case 3:
                System.out.println("Multiplication: " + (a*b));
                break;
            case 4:
                System.out.println("Division: " + (a/b));
                break;
            default:
                System.out.println("Invalid input");
          }
    }
    
}

