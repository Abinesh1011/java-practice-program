package tamilnadu.chennai;

public class Office {
   public Office() {
       System.out.println("no-args constructor Branch Office");
    }
     public final int salary=20000;
    public static void main(String[] args) {
        Office office = new Office();
        office.work();
        office.recruit();
        office.wfh();
        office.do_business_plan();
        System.out.println(office.salary);
    }
    public void work(){
        System.out.println("Working in Office");
    }
    protected void wfh(){
        System.out.println("Working in home");
    }
    void recruit(){
        System.out.println("recruiting in office");
    }
    private void do_business_plan(){
        System.out.println("planning for business");
    }
}