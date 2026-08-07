package ArrayProblems;

import java.util.Scanner;

public class CountEvenNum {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("enter value");
        int[] arr = new int[4];
        int count=0;
        for(int i =0;i<arr.length;i++){
            arr[i]=input.nextInt();
        }
        for(int i =0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
