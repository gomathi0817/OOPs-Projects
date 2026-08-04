package ArrayProblems;

import java.util.Scanner;

public class greaterThan20Count {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[6];
        System.out.println("enter Key");
        int key = input.nextInt();
        int count = 0;
        for(int i=0;i<arr.length;i++) {
            arr[i] = input.nextInt();
        }
        for (int i=0;i<arr.length;i++){
            if(arr[i]>key){
                count++;
            }
        }
        System.out.println(count);
    }
}
