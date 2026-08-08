package TaskElite;
import java.util.Arrays;
public class SumOf1D_Array {
    static void main() {
        int[] arr={1,2,3,4};
        int sum=0;
        int[] result=new int[arr.length];
        for(int i=0;i< arr.length;i++){
            sum=sum+ arr[i];
            result[i]=sum;
        }
        System.out.println(Arrays.toString(result));
    }
}
