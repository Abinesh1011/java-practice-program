package tamilnadu.chennai.college.mgr;
public class College {
    void lab() {
        System.out.println("College lab");
    }
    public void admission() {
        System.out.println("College admission");
    }
    public void canteen() {
        System.out.println("College canteen");
    }
    void auditorium() {
        System.out.println("College auditorium");
    }
    private void cabin_principal() {
        System.out.println("College cabin_principal");
    }
    public static void main(String[] args) {
        College c = new College();
        c.lab();
        c.admission();
        c.canteen();
        c.auditorium();
        c.cabin_principal();
    }
}
