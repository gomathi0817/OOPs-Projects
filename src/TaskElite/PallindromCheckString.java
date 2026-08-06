package TaskElite;
public class PallindromCheckString {
    static void main() {
        String str="hello";//madam is pallindrom
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        if (str.equals(rev)) {
            System.out.println("pallindrom");
        }
        else{
            System.out.println("Not Pallindrom");
        }
    }
}
