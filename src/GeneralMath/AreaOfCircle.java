package GeneralMath;
import java.util.Scanner;
public class AreaOfCircle {
    static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int r= input.nextInt();
        double A=0;
        if(r>=A){
            A=3.14*r*r;
            System.out.println(A);
        }
    }
}
