package TaskElite;
public class FirstNonRepChar {
    public static void main() {
        String str = "swiss";
        int pointer=0;
        for (int i = 0; i < str.length(); i++) {
            for (int j = 1; j < str.length(); j++){
                if (str.charAt(i) == str.charAt(j)) {
                    pointer++;
                }
            }
            if (pointer == 0) {
                System.out.println("First Non-repeating element = " + str.charAt(i));
            }
        }
    }
}
