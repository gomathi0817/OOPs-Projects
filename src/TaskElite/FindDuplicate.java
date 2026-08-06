package TaskElite;
public class FindDuplicate {
    static void main() {
        int[] arr={2,2,4,5,7,7};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }
}