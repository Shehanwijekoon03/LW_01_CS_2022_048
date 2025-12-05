import java.util.Scanner;

public class Q4 {
    static void main() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("input the radius of the inner circle..");
        double innerrad = scanner.nextDouble();
        System.out.println("input the radius of the outer circle..");
        double outerrad = scanner.nextDouble();
         double innerarea = innerrad*innerrad*3.14;
        double outerarea = outerrad*outerrad*3.14;
        double tolarea  = outerarea-innerarea;
        System.out.println((int)tolarea);
     }
}
