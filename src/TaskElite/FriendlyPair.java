package TaskElite;
import java.util.Scanner;
public class FriendlyPair {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter A");
        int A = input.nextInt();
        System.out.println("Enter B");
        int B = input.nextInt();
        int sumA=0;
        int sumB=0;
        for(int i=1;i<A;i++){
            if(A%i==0){
                sumA=sumA+i;
            }
        }
        for(int i=1;i<B;i++){
           if(B%i==0){
               sumB=sumB+i;
           }
        }
        if(sumA*B==sumB*A){
            System.out.println("Friendly paired numbers");
        }
        else{
            System.out.println("not friendly paired numbers");
        }
    }
}