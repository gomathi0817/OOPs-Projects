package ArrayProblems;
import java.util.Arrays;
public class MergeArray {
    static void main() {
        int[] arr={1, 3, 5, 7};
        int[] arr1={0, 2, 6, 8, 9};
        int[] temp=new int[arr.length+arr1.length];
        int k=0;
        for(int i=0;i<arr.length;i++){
            temp[k++]=arr[i];
        }
        for(int i=0;i<arr1.length;i++){
            temp[k++]=arr1[i];
        }
        Arrays.sort(temp);
        for(int i=0;i<arr.length;i++){
            arr[i]=temp[i];
        }
        for(int i=0;i<arr1.length;i++){
            arr1[i]=temp[arr.length+i];
        }
        System.out.println("arr1 = " + Arrays.toString(arr));
        System.out.println("arr2 = " + Arrays.toString(arr1));
    }
}
