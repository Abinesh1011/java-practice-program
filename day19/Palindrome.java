import java.util.*;
public class Palindrome{
    public static void main(String[] args){
        String str=new String();
        System.out.print("Enter a word:");
        Scanner sc = new Scanner(System.in);
        str = sc.nextLine();
        String rev = "";
        for(int i=str.length()-1;i>=0;i--){
            rev = rev + str.charAt(i);
        }
        if(str.equals(rev)){
            System.out.println("It is a palindrome.");
        } else {
            System.out.println("It is not a palindrome.");
        }
    }
}