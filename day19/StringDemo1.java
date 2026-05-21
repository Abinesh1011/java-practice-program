import java.util.*;
public class StringDemo1 {
    public static void main(String[] args) {
        String str = new String("hello");
        System.out.println(str.toUpperCase());
        System.out.println(str);
        String str1 = new String("HELLO");
        System.out.println(str1.toLowerCase());
        System.out.println(str1);
        String str2 = "hello world";
        System.out.println(str2);
        System.out.println(str2.trim());
        String s1 = "hello world";
        char[] ch = s1.toCharArray();
        System.out.println(Arrays.toString(ch));
        String s2 = new String(ch);
        System.out.println(s2);
    }
    
}
