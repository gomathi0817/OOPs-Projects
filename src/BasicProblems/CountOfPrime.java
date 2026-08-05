package BasicProblems;
import java.util.Scanner;
public class CountOfPrime {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int value = input.nextInt();
        int count = 0;
        int rem=0;
        while(value>0) {
            rem = value % 10;
            if (rem % 2 == 1) {
                count++;
                value/=10;
                System.out.println(count);
                System.out.println("It is  Prime number");
            }
            else {
                System.out.println("It is not a Prime number");
            }
        }
    }
}


