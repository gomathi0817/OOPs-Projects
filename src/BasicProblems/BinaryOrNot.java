package BasicProblems;

import java.util.Scanner;

public class BinaryOrNot {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int value = input.nextInt();
        int mod = value%10;
        if(mod == 0 || mod == 1){
            System.out.println("Binary");
        }
        else{
            System.out.println("Not Binary");
        }
    }
}
