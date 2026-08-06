package TaskElite;
public class CommonElements {
    static void main() {
        int[] arr={1,2,3};
        int[] arr1={2,3,4};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr1.length;j++){
                if(arr[i]==arr1[j]){
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }
}