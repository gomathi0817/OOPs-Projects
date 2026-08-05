package BasicProblems;

import java.util.Scanner;

public class ArmstrongNumber {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int sum = 0;
        int dup = num;
        while(num>0){
            int rem = num%10;
            sum = sum+(rem*rem*rem);
            num/=10;
        }
        if(dup==sum){
            System.out.println("Amstrong number");
        }
        else{
            System.out.println("Not Amstrong number");
        }


    }
}
