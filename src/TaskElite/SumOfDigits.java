package TaskElite;
import java.util.Scanner;
public class SumOfDigits {
    static void main() {
        Scanner input = new Scanner(System.in);
        int num= input.nextInt();
        int sum=0;
        while(num>0){
            sum+=num%10;
            num=num/10;
        }
        System.out.println(sum);
    }
}
