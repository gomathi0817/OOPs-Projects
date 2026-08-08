package TaskElite;
public class RevEachWord {
    static void main() {
        String str="Hello World";
        char[] arr=str.toCharArray();
        int start=0;
        for(int i=0;i<=str.length();i++){
            if((i== arr.length)||(arr[i]==' ')){
                int end=i-1;
                while(start<end){
                    char temp=arr[start];
                    arr[start]=arr[end];
                    arr[end]=temp;
                    start++;
                    end--;
                }
                start=i+1;
            }
        }
        System.out.println(arr);
    }
}
