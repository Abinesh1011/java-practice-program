import java.util.Scanner;
public class Program32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number(as string): "); 
        String str = sc.nextLine();   
        int result = 0;
        int i = 0;
        while(i < str.length()){
            char ch = str.charAt(i);
            int digit = ch - '0';
            result = result * 10 + digit;
            i++;
        }
        System.out.println("Converted number = "+ result);
    }
}
