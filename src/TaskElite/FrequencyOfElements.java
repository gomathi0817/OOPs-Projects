package TaskElite;
public class FrequencyOfElements {
    static void main() {
        int[] arr={1,1,1,2,2,2,3,9,7,4,4,};
        int count=1;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                count++;
            }
            else{
                System.out.println(arr[i]+"="+count);
                count=1;
            }
        }
        //To print the last element in the  array with count.
        System.out.println(arr[arr.length-1]+"="+count);
    }
}
