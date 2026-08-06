package TaskElite;
import java.util.Scanner;
public class LCM {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a and b:");
        int a = input.nextInt();
        int b = input.nextInt();
        int hcf = 1;
        for (int i = 1; i <= a || i <= b; i++) {
            if (a % i == 0 && b % i == 0) {
                hcf = i;
            }
        }
        int lcm = (a * b) / hcf;
        System.out.println("The LCM: " + lcm);
    }
}