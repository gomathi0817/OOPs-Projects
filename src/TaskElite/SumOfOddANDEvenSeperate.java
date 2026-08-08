package TaskElite;
import java.util.Arrays;
public class SumOfOddANDEvenSeperate {
    static void main() {
        int[] arr={0,1,2,3,4,5};
        int oddSum=0;
        int EvenSum=0;
        int[] EvenResult=new int[arr.length];
        int[]Oddresult=new int[arr.length];
        int i=0;
        while(i< arr.length){
            if(arr[i]%2==0){
                EvenSum+=arr[i];
                EvenResult[i]=EvenSum;
            }
            else if(arr[i]%2==1){
                oddSum+=arr[i];
                Oddresult[i]=oddSum;
            }
            i++;
        }
        System.out.println(Arrays.toString(Oddresult));
        System.out.println(Arrays.toString(EvenResult));
    }
}
