package TaskElite;
public class First_Sec_LastPlacing {
    static void main() {
        int[] arr= {6,7,8,9};
        int[] arr1=new int[8];
        arr1[0]=10;
        arr1[1]=20;
        int last=30;
        for(int i=0;i<arr.length;i++){
            arr1[i+2]=arr[i];
        }
        arr1[arr1.length-1]=last;
        for(int i=0;i< arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
    }
}
