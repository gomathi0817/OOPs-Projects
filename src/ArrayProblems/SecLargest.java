package ArrayProblems;
public class SecLargest {
    static void main() {
        int[] arr ={10,5,3,9,45};
        int largest=0;
        int seclarge=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                seclarge=largest;
                largest=arr[i];
            }
            else if((arr[i]>seclarge)&&(arr[i]==largest)){
                seclarge=arr[i];
            }
        }
        System.out.println("largest = "+largest);
        System.out.println("second largest = "+seclarge);
    }
}
