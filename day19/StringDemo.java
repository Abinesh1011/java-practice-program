public class StringDemo {
   public static void main(String[] args){
    String str = new String ("hello world");
    System.out.println(str.indexOf("world"));
    System.out.println(str.indexOf(101));
    System.out.println(str.lastIndexOf("1"));
    System.out.println(str.substring(6,10));
    System.out.println(str.substring(6));
    System.out.println(str.charAt(3));
    
   } 
}
