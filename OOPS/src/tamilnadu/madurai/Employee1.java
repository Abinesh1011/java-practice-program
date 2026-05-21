package tamilnadu.madurai;
import tamilnadu.chennai.Office;
public class Employee1 {
    String name;
    public static void main(String[] args){
        Employee1 employee = new Employee1();
        employee.name="LUFFY";
        Office office=new Office();
        office.work();
        System.out.println(office.salary);
    }
}
