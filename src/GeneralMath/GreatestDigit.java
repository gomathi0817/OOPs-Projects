package GeneralMath;
import java.util.Scanner;
public class GreatestDigit {
    static void main() {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = input.nextInt();
        int max=0;
        while(num>0){
            int rem=num%10;
            if(rem>max){
                max=rem;
            }
        num=num/10;
        }
        System.out.println("The greatest digit = "+max);

    }
}
