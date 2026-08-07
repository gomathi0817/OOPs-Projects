package ArrayProblems;
import java.util.Scanner;
public class oddReplace1 {
    static void main() {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[5];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                arr[i]=1;
            }
            System.out.println(arr[i]);
        }
    }
}