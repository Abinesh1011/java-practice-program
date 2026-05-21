import java.util.Scanner;
public class Program5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a temperature in fahrenheit: ");
        float f = sc.nextFloat();
        float celsius = (f-32)*5/9;
        System.out.println("fahrenheit: " + f);
        System.out.println("celsius: " + celsius);
    }
}
