// Parent Class
class Currency {
    // Method overridding
    void convert() {
        System.out.println("Currency Conversion");
    }
}

// Child Class
public class CurrencyConverter extends Currency {
    // Method Overloading - Compiletime Polymorphism
    void convert(double amount) {
        System.out.println("Entered Amount: " + amount);
    }
    void convert(double amount, double exchangeRate) {
        double result = amount * exchangeRate;
        System.out.println("Converted Amount: " + result);
    }

    // Method Overriding - Runtime Polymorphism
    @Override
    void convert() {
        double amount = 100;
        double exchangeRate = 86;
        double result = amount * exchangeRate;
        System.out.println("Converting USD to INR");
        System.out.println("Amount: " + amount);
        System.out.println("Exchange Rate: " + exchangeRate);
        System.out.println("Converted Amount: " + result + " INR");
    }
}



// Main Class
class Demo {
    static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();
        System.out.println("Compile-time Polymorphism");
        converter.convert(100);
        converter.convert(100, 86);

        System.out.println();//To process at next line

        System.out.println("Run-time Polymorphism");
        Currency obj = new CurrencyConverter();
        obj.convert();
    }
}