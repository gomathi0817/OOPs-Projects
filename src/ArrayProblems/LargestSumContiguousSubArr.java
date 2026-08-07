//KADANE'S ALGORITHM
package ArrayProblems;
public class LargestSumContiguousSubArr {
    static void main() {
        int[] arr={-2,-3,4,-1,-2,1,5,-3};
        int currentSum=0;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i< arr.length;i++){
            currentSum+=arr[i];
            if(currentSum>maxsum){
                maxsum=currentSum;
            }
            if(currentSum<0){
                currentSum=0;
            }
        }
        System.out.println("Maximum sum = "+maxsum);
    }
}
