public class Demo2 {
    void sumDigit(int n, int sum){
        if(n==0){
            System.out.println(sum);
            return;
        }
        int rem = n%10;
        sum = sum + rem;
        sumDigit(n/10, sum);
    }
    public static void main(String[] args) {
        Demo2 d = new Demo2();
        d.sumDigit(123, 0);
    }
}
