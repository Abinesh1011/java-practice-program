public class StringDemo3 {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("hello");
        System.out.println(sb.hashCode());
        sb.append(" world");
        System.out.println(sb.hashCode());
        System.out.println(sb);
        StringBuilder sb1 = new StringBuilder("hello");
        sb1.insert(1,"world");
        System.out.println(sb1);
        StringBuilder sb2=new StringBuilder("hello");
        System.out.println(sb2.reverse());
        System.out.println(sb2);
        StringBuilder sb3 = new StringBuilder("sky");
        System.out.println(sb3.deleteCharAt(1));
    }
}