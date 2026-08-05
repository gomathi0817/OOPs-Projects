package TaskElite;
import java.util.Scanner;
public class FactorOfNum {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num= input.nextInt();
        int count=0;
        for(int i=1;i<num;i++){
            if(num%i==0){
                count++;
                System.out.println(i+" ");
            }
        }
        System.out.print("count = "+count);
    }
}