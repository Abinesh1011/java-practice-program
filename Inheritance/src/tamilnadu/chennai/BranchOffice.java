package tamilnadu.chennai;

public class BranchOffice extends Office {
    public BranchOffice(){
        System.out.println("no-args constructor Branch Office");
    }
    public static void main(String[]args){
        BranchOffice b = new BranchOffice();
        b.celebrate_local_function();
        b.work();
        b.wfh();
        b.recruit();
        System.out.println(b.salary);
    }
    public void celebrate_local_function() {
        System.out.println("celebrate_local_function");
    }
}
