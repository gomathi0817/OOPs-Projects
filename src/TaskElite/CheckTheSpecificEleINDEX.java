package TaskElite;

public class CheckTheSpecificEleINDEX {
    static void main() {
        int[] arr={5,68,75,23,88,100};
        int key=23;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                System.out.println("Index = "+i);
            }
        }
    }
}
