package TaskElite;
import java.util.Scanner;
public class Factorial {
    static void main() {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n= input.nextInt();
        int fact= 1;
        while(n>0){
            fact=fact*n;
            n--;
        }
        System.out.println("The factorial is "+fact);
    }
}