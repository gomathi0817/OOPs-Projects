package SubString;

import java.util.ArrayList;

public class subArrMul {
    static void main() {
        ArrayList<Integer> arr=new ArrayList<>();
        ArrayList<Integer> res=new ArrayList<>();
        int n=12;
        arr.add(6);
        arr.add(2);
        arr.add(1);
        arr.add(4);
        arr.add(3);
        //System.out.println(arr);
        for(int i=0;i<arr.size()-1;i++){
            if(arr.get(i) *arr.get(i+1)==n){
                System.out.print("["+arr.get(i)+","+arr.get(i+1)+"]");
            }
            for(int j=i+1;j<arr.size()-1;j++){
                if(arr.get(i) *arr.get(j)* arr.get(j+1)==n){
                    System.out.print("["+arr.get(i)+","+arr.get(j)+","+arr.get(j+1)+"]");
                }
            }
        }
    }
}
