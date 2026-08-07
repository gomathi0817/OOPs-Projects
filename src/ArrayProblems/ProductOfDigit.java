package ArrayProblems;
import java.util.*;
public class ProductOfDigit {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int[] arr = {2,6,7};
        int max = arr[0];
        int secmax = arr[0];
        for(int i=1;i< arr.length;i++){
            if(arr[i]>max){
                secmax=max;
                max=arr[i];
            }
            else if(arr[i]>secmax){
                secmax=arr[i];
            }
        }
        System.out.println(max);
        System.out.println(secmax);
        int prod = max*secmax;
        System.out.println(prod);
    }
}

