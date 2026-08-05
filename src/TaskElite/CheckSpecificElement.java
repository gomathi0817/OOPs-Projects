package TaskElite;
public class CheckSpecificElement {
    static void main() {
        int[] arr={62,41,30,67,52};
        int key=52;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                System.out.println("Element found at index of "+i);
            }
        }
    }
}
