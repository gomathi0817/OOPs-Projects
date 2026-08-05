package BasicProblems;

import java.util.Scanner;

public class costAndSellingPrice {
    static void main() {
        Scanner input = new Scanner(System.in);
        int CP = input.nextInt();
        int SP = input.nextInt();
        if(SP>CP){
            System.out.println("Profit");
        }
        else if (SP>CP) {
            System.out.println("loss");
        }
        else{
            System.out.println("invalid");
        }

    }
}
