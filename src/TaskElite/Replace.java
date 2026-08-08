package TaskElite;

public class Replace {
    static void main() {
        String str = "banana";
        char[] arr=str.toCharArray();
        for (int i = 0; i < str.length(); i++) {
            if (arr[i]== 'a') {
                arr[i]='o';
            }
        }
        System.out.println(arr);
    }
}
