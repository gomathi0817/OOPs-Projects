package ArrayProblems;
import java.util.Scanner;
public class PositiveOrNegative {
    static void main() {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[4];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }
        boolean is_pos = true;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                is_pos = false;
            }
        }
        if (is_pos == true) {
                System.out.println("True");
        }
        else {
                System.out.println("False");
        }
    }
}


