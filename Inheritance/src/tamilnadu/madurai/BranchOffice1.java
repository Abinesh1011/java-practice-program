package tamilnadu.madurai;
import tamilnadu.chennai.Office;
public class BranchOffice1 extends Office {
    BranchOffice1(){
        System.out.println("no-args constructor branch office 1 ");
    }
    public static void main(String[] args) {
        BranchOffice1 b = new BranchOffice1();
        b.work();
        b.wfh();
        System.out.println(b.salary);
    }
}
