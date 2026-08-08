package TaskElite;
import java.util.Arrays;
public class  SumOf1DArray_WhileLoop {
    static void main() {
        int[] arr={1,2,3,4};
        int sum=0;
        int[] result=new int[arr.length];
        int i=0;
        while(i< arr.length){
            sum=sum+arr[i];
            result[i]=sum;
            i++;
        }
        System.out.println(Arrays.toString(result));
    }
}
