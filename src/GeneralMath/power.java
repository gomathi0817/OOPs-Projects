package GeneralMath;

import java.util.Scanner;

public class power {
    static void main(String[]args) {
        Scanner input=new Scanner(System.in);
        int n= input.nextInt();
        boolean b = false;
        if(n%4==0){
            n=n/4;
            b = true;
        }
        System.out.println(b);
    }
}
