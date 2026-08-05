package TaskElite;

public class AvgOfArrElements {
    static void main() {
        int[] arr={2,3,4,5,6};
        int avg=0;
        int total= 0;
        for(int i=0;i<arr.length;i++){
            int sum=total+arr[i];
            total=sum;
            avg=total/ arr.length;
        }
        System.out.println(avg);
    }
}
