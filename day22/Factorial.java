public class Factorial {
    void printNumber(int n){
        if (n==1){
            System.out.println(1);
            return;
        }
        printNumber(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        Factorial f = new Factorial();
        f.printNumber(5);
    }
}
