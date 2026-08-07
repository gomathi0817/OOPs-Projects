package ArrayProblems;
import java.util.Scanner;
public class MultipleBy3 {
    static void main() {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[6];
        for(int i=0;i<arr.length;i++) {
            arr[i] = input.nextInt();
        }
        for (int i=0;i<arr.length;i++){
            if(arr[i]%3==0){
                System.out.println(arr[i]);
            }
        }
    }
}
