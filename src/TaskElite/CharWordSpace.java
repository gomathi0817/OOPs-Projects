package TaskElite;

public class CharWordSpace {
    static void main() {
        String str="Hello World";
        int countChar=0;
        int countWord=0;
        int countspace=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' '){
                countspace++;
            }
            else if(str.charAt(i)!=' '){
                countChar++;
            }
        }
        System.out.println("Character = "+countChar);
        System.out.println("Word = "+countWord);
        System.out.println("Space = "+countspace);
    }
}
