import java.util.*;
public class Alphabet {
    public static void main(String[] args){
        System.out.print("Enter a character:");
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if(ch>='a'&&ch<='z' || ch>='A'&&ch<='Z'){
            System.out.println("It is an alphabet.");
        } else {
            System.out.println("It is not an alphabet.");
        }
    }
}
