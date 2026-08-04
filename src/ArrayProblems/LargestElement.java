package ArrayProblems;

import java.util.Scanner;

public class LargestElement {
    static void main() {
        Scanner input=new Scanner(System.in);
        int[] arr={10,25,3,99,45};
        int largest=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    largest=arr[i];
                }
            }
        }
        System.out.println(largest);
    }
}
