package tamilnadu.chennai;

public class Employee {
    String name;
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.name="ZORO";
        Office office=new Office();
        office.work();
        office.wfh();
    }

}
