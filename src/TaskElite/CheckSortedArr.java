package TaskElite;

public class CheckSortedArr {
    static void main() {
        int[] arr={1,2,4,6,8};
        boolean issorted=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                issorted=false;
                break;
            }
        }
        System.out.println(issorted ? "sorted" : "unsorted");
    }
}
