package ArrayProblems;
import java.util.Scanner;
public class lessThan10 {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]<10){
                System.out.println(arr[i]);
            }
        }
    }
}
