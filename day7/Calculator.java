public class Calculator {
    //method declaration
    // without arguments without returntype
    void add() {
        int a = 10 , b = 20 ;
        System.out.println(a + b);
    }
    // with arguments without returntype
    void mul(double a , double b) {
        System.out.println(a * b);
    }
   public static void main (String[] args) {
        Calculator c = new Calculator();
        c.add();
        int result = c.sub();
        System.out.println(result);
        c.mul(2.0 , 4.0);
        result=div(4,2);
        System.out.println(result);
    }
    // without arguments with returntype
    int sub() {
        int a = 10 , b = 20 ;
        return a - b ;
    }
    static int div(int a , int b) {
        return a / b ;
    }
}
