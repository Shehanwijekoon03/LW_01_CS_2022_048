import java.util.Scanner;

public class Q3 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the length in centimeters");
        double length = scanner.nextInt();
        double inchest = length/2.54;
        double feet = inchest/12;
        double inch = inchest%12;
        System.out.println(  (int)feet+" feet ");
        System.out.println((int)inch+" inches");
    }
}
