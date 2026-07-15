package PharmacyManagementSystem;

import java.util.Scanner;

public class Medicine {
    String Name;
    String expirydate;
    double price;
    int Quantity;


    void getMedicine(){
        Scanner n=new Scanner(System.in);

        System.out.println("Enter the medicine name:");
        Name = n.nextLine();

        System.out.println("Enter the price:");
        price = n.nextDouble();

        System.out.println("Enter the quantity:");
        Quantity = n.nextInt();
        n.nextLine();

        System.out.println("Enter expiry date (DD/MM/YYYY):");
        expirydate = n.nextLine();
    }
    //Method
    void displayMedicine() {
        System.out.println("\n----------Medicinal Details------------");
        System.out.println("Medicine    :" + Name);
        System.out.println("Price       :" + price);
        System.out.println("Quantity    :" + Quantity);
        System.out.println("Expiry Date :" + expirydate);
    }
    class Bill{
        double Total;

        void generateBill() {

            Total = price * Quantity;

            System.out.println("\n__________BILLING__________");
            System.out.println("Medicine: " + Name);
            System.out.println("Price: " + price);
            System.out.println("Quantity: " + Quantity);
            System.out.println("---------TOTAL-------");
            System.out.println("Total = " + Total);
        }
    }
}


class Demo{
    static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.println("How many medicines do you want to add?");
        int count = n.nextInt();
        n.nextLine();

        Medicine[] med = new Medicine[count];
        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details of medicine " + (i + 1));

            med[i] = new Medicine();
            med[i].getMedicine();
        }
        System.out.println("/n==========MEDICINE LIST==========");
        double grandTotal=0;
        for (int i = 0; i < count; i++) {
            med[i].displayMedicine();
            Medicine.Bill B = med[i].new Bill();
            B.generateBill();
            grandTotal+=med[i].price*med[i].Quantity;
        }
        System.out.println("\n=======================");
        System.out.println("GRANT TOTAL BILL = "+grandTotal);
    }
}