package TaskElite;
public class SecondLargest {
    static void main() {
        int[] arr ={10,25,70,99,105};
        int largest=0;
        int seclarge=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                seclarge=largest;
                largest=arr[i];
            }
            else if(arr[i]>seclarge){
                seclarge=arr[i];
            }
        }
        System.out.println(" largest = "+largest);
        System.out.println("second largest = "+seclarge);
    }
}
