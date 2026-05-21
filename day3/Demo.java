public class Demo {
    public static void main (String[] args) {
        boolean hasHallTicket = true;
        int percentage = 90;
        if (hasHallTicket) {
            if (percentage >= 90) {
                System.out.println("Student is eligible for the exam.");
            } else {
                System.out.println("pay fine");
            }
        } else {
            System.out.println("student is not eligible for the exam");
        }
    }
}

