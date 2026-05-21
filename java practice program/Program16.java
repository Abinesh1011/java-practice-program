import java.util.Scanner;
public class Program16 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = sc.nextInt();
        int reverse = 0;
        while(a!=0){
            int digit = a%10;
            reverse=reverse*10+digit;
            a/=10;
        }
        System.out.println("Reverse of the number: " + reverse);

    }
}
