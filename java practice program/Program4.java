import java.util.Scanner;
public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principal amount:");
        Double p=sc.nextDouble();
        System.out.println("Enter the time period:");
        Double r=sc.nextDouble();
        System.out.println("Simple Interest:");
        Double n=sc.nextDouble();
        Double si=(p*r*n)/100;
        System.out.println(si);

    }
    
}
