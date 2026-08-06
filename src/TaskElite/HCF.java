package TaskElite;

import java.util.Scanner;

public class HCF {
    static void main() {
        Scanner input=new Scanner(System.in);
        int a= input.nextInt();
        int b= input.nextInt();
        while(a!=b){
            if(a>b){
                a-=b;
            }
            else{
                b-=a;
            }
        }
        System.out.println("The HCF: "+a);
    }
}
