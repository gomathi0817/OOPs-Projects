package TaskElite;
import java.util.Scanner;
public class GCD {
    static void main() {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a and b");
        int num= input.nextInt();
        int num1= input.nextInt();
        while (num1!=0){
            int temp=num1;
            num1=num%num1;
            num=temp;
        }
        System.out.println("The GCD: "+num);
    }
}