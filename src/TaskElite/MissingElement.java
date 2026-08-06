package TaskElite;
public class MissingElement {
    static void main() {
        int[] arr={1,3,7,4,2,5};
        int n=arr.length+1;//largest num in array
        int sum=0;
        int sum1=(n*(n+1))/2;
        //FORMULA==(n*(n+1))/2
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        int missing=sum1-sum;
        System.out.println(missing);
    }
}
