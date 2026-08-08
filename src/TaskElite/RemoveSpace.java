package TaskElite;
public class RemoveSpace {
    static void main() {
        String str="Java World";
        char[] arr=str.toCharArray();
        int index=0;
        for(int i=0;i<str.length();i++){
            if(arr[i]!=' '){
                arr[index]=arr[i];
                index++;
            }
        }
        System.out.println(new String(arr,0,index));
    }
}
