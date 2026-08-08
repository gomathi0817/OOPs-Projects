package TaskElite;
public class ThirdLargest {
    static void main() {
        int[] arr={2,99,45,32,17};
        int k= arr.length;
        for(int i=0;i<=k;i++){
            for(int j=i+1;j<k;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println("Third Largest = "+arr[k-3]);
    }
}
