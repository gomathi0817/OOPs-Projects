package SubString;
public class Multiplication {
    static void main() {
        int[]arr={6,2,1,4,3};
        int N=12;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]*arr[j]==N){
                    System.out.print("["+arr[i]+","+arr[j]+"]");
                }
                for(int k=j+1;k<arr.length;k++){
                    if(arr[i]*arr[j]*arr[k]==N){
                        System.out.print("["+arr[i]+","+arr[j]+","+arr[k]+"]");
                    }
                }
            }
        }
    }
}
