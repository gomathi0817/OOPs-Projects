package GeneralMath;

import java.util.Scanner;

public class BankProblem {
    static void main() {
        Scanner input = new Scanner(System.in);
        int initAmt = input.nextInt();
        int amtN = input.nextInt();
        System.out.println("ATTEMP-1:Enter your withdrawal amount:");
        if (initAmt < amtN) {
            System.out.println("ATTEMPT failed INSUFFICIENT BALANCE");
            System.out.println("ATTEMP-2:Enter your withdrawal amount:");
        }
        else if(initAmt>amtN) {
            int Balance = initAmt - amtN;
            System.out.println("BALANCE:" + Balance);
            System.out.println("THANK YOU!!");
            System.out.println("ATTEMP-3:Enter your withdrawal amount:");
        }
        else if(initAmt==amtN) {
            System.out.println("WITHDRAWAL IS DONE");

        }

        else{
            System.out.println("ALL THE ATTEMPTS ARE FAILED");
            System.out.println("Invalid");

        }
    }
}
