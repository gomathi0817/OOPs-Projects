package ArrayProblems;
import java.util.Arrays;
public class KthMaxANDKthMin {
    static void main() {
        int[] arr={7,10,4,3,20,15};
        int K=3;
        Arrays.sort(arr);
        int min=arr[K-1];
        int max=arr[arr.length-K];
        System.out.println("Kth Maximum = "+max);
        System.out.println("Kth Minimum = "+min);
    }
}
