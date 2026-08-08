package TaskElite;
public class RemoveDuplicates {
    static void main() {
        int[] arr={1,2,2,3,4,4,5};
        for(int i=0;i<arr.length;i++){
            boolean isduplicate=false;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    isduplicate=true;
                }
            }
            if(!isduplicate){
                System.out.print(arr[i]+" ");
            }
        }

    }
}
