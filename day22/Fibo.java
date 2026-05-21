public class Fibo {
    void printFibo(int n, int a, int b) {
        if(n==0) {
            return;
        }
        System.out.print(a+" ");
        printFibo(n-1, b, a+b);
    }
    public static void main(String[] args) {
        /*int n=5;
        int a=0;b=1;
        System.out.println(a+" "+b);
        for(int i=2;i<n;i++){
            int c=a+b;
            System.out.print(c+" ");
            a=b;
            b=c;
         }
         */
        Fibo f = new Fibo();
        f.printFibo(5, 0, 1);
    }
}
