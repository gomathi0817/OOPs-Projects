package BasicProblems;

import java.util.Scanner;

public class BuzzNumber {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        if(num%7==0||num%10==7) {
            System.out.println("buzz number");
        }
        else{
            System.out.println("Not buzz number");
        }

    }
}
