package TaskElite;
import java.util.Scanner;
public class PerfectNumber {
    static void main() {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the number");
        int n= input.nextInt();
        int sum=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum=sum+i;
            }
        }
        if (n == sum) {
            System.out.println("Perfect Number");
        }
        else{
            System.out.println("Not Perfect number");
        }
    }
}
