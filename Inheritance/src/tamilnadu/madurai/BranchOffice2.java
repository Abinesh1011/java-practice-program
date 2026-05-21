package tamilnadu.madurai;
import tamilnadu.chennai.BranchOffice;
public class BranchOffice2 extends BranchOffice{
    BranchOffice2(){
        System.out.println("no-args constructor in branch office2");
    }
    public static void main(String[] args){
        BranchOffice2 b = new BranchOffice2();
        b.provide_lunch();
        b.work();
        b.wfh();
        b.celebrate_local_function();
        System.out.println(b.salary);
    }
    void provide_lunch()
    {
        System.out.println("lunch provided");
    }
    void get_salary()
    {
        System.out.println(super.salary);
    }
}