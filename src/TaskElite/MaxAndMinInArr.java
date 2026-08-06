package TaskElite;

public class MaxAndMinInArr {
    static void main() {
        int[] arr={4,73,3,50,2,87};
        int max=0;
        int min=0;
        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length;j++){
                if(arr[i]>arr[j]) {
                    max = arr[i];
                }
                else if(arr[i]<arr[j]){
                    min=arr[i];
                }
            }
        }
        System.out.println("max = "+max);
        System.out.println("min = "+min);
    }

}
