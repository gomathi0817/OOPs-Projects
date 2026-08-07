package ArrayProblems;
import java.util.Arrays;
public class MinimizeDifference {
    static int minimumDifference(int[] arr, int k){
        Arrays.sort(arr);
        int n=arr.length;
        int ans=arr[n-1]-arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]-k<0){
                continue;
            }
            int min=Math.min(arr[0]+k,arr[i]-k);
            int max=Math.max(arr[i-1]+k,arr[n-1]-k);
            ans=Math.min(ans,max-min);
        }
        return ans;
    }
    static void main() {
        int[] arr={1,5,8,10};
        int k=2;
        System.out.println(minimumDifference(arr,k));
    }
}
