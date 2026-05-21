package tamilnadu.chennai;

public class Office {
    public final int salary=20000;
    //constructor  -no-argument constructor
    public Office() {
        System.out.println("Welcome to Office");
    }
    public static void main(String[] args) {
        Office office = new Office();
        office.work();
        office.wfh();
        office.recruit();
        office.travel_allowance();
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
    void travel_allowance(){
        System.out.println("travelling to office");
    }
    private void do_business_plan(){
        System.out.println("planning for business");
    }
}
