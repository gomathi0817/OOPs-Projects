package GeneralMath;
import java.util.Scanner;
public class FibonacciSeries {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num= input.nextInt();
        int first = 0;
        int sec = 1;
        if(num>=1){
            System.out.print(first);
        }
        if(num>=2){
            System.out.print(" "+sec);
        }
        int nextnum=0;
        for(int i=3;i<=num;i++) {
            nextnum = first + sec;
            first = sec;
            sec = nextnum;
            System.out.print(" "+nextnum);
        }
    }
}
