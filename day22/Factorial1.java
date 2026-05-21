public class Factorial1 {
    void printNumber(int n){
        if (n==1){
            System.out.println(1);
            return;
        }
        System.out.println(n); 
        printNumber(n-1);
    }
    public static void main(String[] args) {
        Factorial1 f = new Factorial1();
        f.printNumber(5);
    }
}
