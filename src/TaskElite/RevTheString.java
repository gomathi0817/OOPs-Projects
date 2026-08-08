package TaskElite;

public class RevTheString {
    static void main() {
        String str="java";
        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev+=str.charAt(i);
        }
        System.out.println(rev);
    }
}
