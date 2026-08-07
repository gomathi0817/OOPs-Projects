package ArrayProblems;
public class Intersection {
    static void Intersection(int[] A,int[] B) {
        for(int i=0;i<A.length;i++){
            for(int j=0;j<B.length;j++){
                if(A[i]==B[j]){
                    System.out.print(A[i]+" ");
                    break;
                }
            }
        }
    }
    public static void main(String[] args) {
        int[] A={1,2,3};
        int[] B={2,3,4};
        Intersection(A,B);
    }
}
