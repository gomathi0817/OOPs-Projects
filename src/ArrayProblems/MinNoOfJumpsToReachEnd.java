package ArrayProblems;
public class MinNoOfJumpsToReachEnd {
    static int minJumps(int[] arr){
        int n=arr.length;
        if(n==1){
            return 0;
        }
        if(arr[0]==0){
            return -1;
        }
        int jump=0;
        int currEnd=0;
        int farthest=0;
        for(int i=0;i<n;i++){
            farthest=Math.max(farthest,i+arr[i]);
            if(i==currEnd){
                jump++;
                currEnd=farthest;
                if(currEnd>=n-1){
                    break;
                }
            }
        }
        if(currEnd<n-1){
            return -1;
        }
        return jump;
    }
    static void main() {
        int[] arr={1,3,5,8,9,2,6,7,6,8,9};
        System.out.println(minJumps(arr));
    }
}