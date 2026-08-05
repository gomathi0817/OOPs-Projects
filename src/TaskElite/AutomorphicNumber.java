package TaskElite;
import java.util.Scanner;
public class AutomorphicNumber {
    static void main() {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the number");
        int num= input.nextInt();
        int sqrt=num*num;
        int count=0;
        int temp=num;
        while(temp!=0){
            temp=temp/10;
            count++;
        }
        temp=sqrt;
        int rem=0;
        int rev=0;
        for(int i=0;i<count;i++){
            rem=temp%10;
            rev=rev*10+rem;
            temp=temp/10;
        }
        if(rev==num){
            System.out.println("Automorphic");
        }
        else{
            System.out.println("Not automorphic");
        }
    }
}
