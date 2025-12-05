import java.util.Scanner;

public class Q1 {
    static void main() {

        System.out.println("Enter a word with odd number of letters....");
        Scanner scanner = new Scanner(System.in);
        String word = scanner.nextLine();
        int length = word.length();
        int midind = length/2;
        char middlechar = word.charAt(midind);
        System.out.println("Middle character is :  "+ middlechar);
    }
}
