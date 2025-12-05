import java.util.Scanner;

public class Q2 {
    static void main() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your first name...");
        String fname = scanner.nextLine();
        System.out.println("Enter your second name...");
        String sname = scanner.nextLine();
        System.out.println("Enter your last name...");
        String lname = scanner.nextLine();
        System.out.println(lname+" "+fname+" "+sname.charAt(0)+".");

    }
}
