package BasicProblems;

import java.util.Scanner;

public class DuckNumber {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int num=input.nextInt();
        int count = 0;
        while(num>0) {
            int mod = num % 10;
            if (mod == 0) {
                count++;
            }
            num = num / 10;
        }
        if(count>0){
            System.out.println("Duck Number");
        }
        else{
            System.out.println("Not Duck Number");
        }

    }
}
