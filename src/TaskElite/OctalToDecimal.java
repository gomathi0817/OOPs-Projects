package TaskElite;
import java.util.Scanner;
public class OctalToDecimal {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter octal number. ");
        int octal=sc.nextInt();
        int decimal=0;
        int n=0;
        while(octal>n){
            int temp=octal%10;
            decimal+=temp*Math.pow(8,n);
            octal/=10;
            n++;
        }
        System.out.println("Decimal = "+decimal);
    }
}
