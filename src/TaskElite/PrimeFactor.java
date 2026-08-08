package TaskElite;

import java.util.Scanner;

public class PrimeFactor {
    static void main() {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number");
        int n= input.nextInt();
        for(int i=2;i<=n;i++){
            if(n%i==0){
                System.out.print(i+" ");
                n=n/i;
            }
        }
    }
}
