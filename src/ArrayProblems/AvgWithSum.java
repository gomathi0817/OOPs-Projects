package ArrayProblems;
import java.util.Scanner;
public class AvgWithSum {
    static void main() {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[5];
        int sum =0;
        int avg = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            sum=sum+arr[i];
            avg = (sum/arr.length);
        }
        //greater than 3 print avg num;
        System.out.println(avg);
//        for (int i = 0; i < arr.length; i++) {
//            if (avg > 3) {
//                System.out.println(arr[i]);
//            }
       // }
    }
}
