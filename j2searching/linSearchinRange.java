package j2searching;
import java.util.* ;

public class linSearchinRange {
    public static void main(String[] args){
        int[] arr = {2,3,1,55,7,9,10} ;
        Scanner sc = new Scanner(System.in) ;
        int target = 3;
        System.out.println(searchh(arr, target, 1, 4)) ;
    }
    static boolean searchh(int[] arr, int target, int start, int end){
        for(int i=start; i<end; i++){
            if(arr[i] == target){
                return true;
            }
        }
        return false ;

    }
}
