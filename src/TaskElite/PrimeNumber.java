package TaskElite;
import java.util.Scanner;
public class PrimeNumber {
    static void main() {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the number:");
        int n= input.nextInt();
        int count=0;
        if(n<=2){
            System.out.println("not a prime");
        }
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count>2){
            System.out.println("The number "+n+" is not a prime");
        }
        else{
            System.out.println("The number "+n+" is a prime");
        }
    }
}
