package ArrayProblems;

public class FindDuplicate {
    static int findDuplicate(int[] arr){
        int slow=arr[0];
        int fast=arr[0];
        do{//do loop is used because both slow pointer and fast pointer start at the same time
            slow=arr[slow];
            fast=arr[arr[fast]];
        }
        while (slow!=fast);{
            slow=arr[0];
            while(slow!=fast){
                slow=arr[slow];
                fast=arr[fast];
            }
            return slow;
        }
    }

    static void main() {
        int[] arr={1,3,4,2,2};
        System.out.println(findDuplicate(arr));
    }
}
