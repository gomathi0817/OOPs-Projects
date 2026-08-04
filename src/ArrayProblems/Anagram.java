package ArrayProblems;
import java.util.Arrays;
public class Anagram {
    static void main(String[]args) {
        String str1 = "bilgat";
        String str2 = "silent";
        boolean isAnagram = false;

        if(str1.length()==str2.length()){
            Arrays.sort(str1.toCharArray());
            Arrays.sort(str2.toCharArray());
        }

        for(int i=0;i<str1.length();i++){
            for(int j=0;j<str2.length();j++){
                char ch1=str1.charAt(i);
                char ch2=str2.charAt(j);

                if(ch1==ch2){
                    isAnagram = true;
                }
            }
        }
        if(isAnagram=true){
            System.out.println("True");
        }
        else{
            System.out.println("false");
        }
    }
}
