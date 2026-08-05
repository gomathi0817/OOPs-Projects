package TaskElite;
import java.util.Scanner;
public class BinaryToDecimal {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the binary:");
        int binary = sc.nextInt();
        int decimal=0;
        int base=1;

        while(binary>0){
            int last = binary%10;
            decimal+=last*base;
            base*=2;
            binary/=10;
        }
        System.out.println(decimal);
    }
}
