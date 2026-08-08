package TaskElite;

public class RemoveDupInString {
    static void main() {
        String str="java programming";
        String result="";
        for(int i=0;i<str.length();i++){
            char ch= str.charAt(i);

            if(!result.contains(ch+"")){
                result+=ch;
            }
        }
        System.out.println(result);
    }
}
