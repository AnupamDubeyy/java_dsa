package j0array;
import java.util.* ;

public class array1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in) ;
        System.out.println("Enter The Size Of The Array ") ;
        int size = sc.nextInt() ;
        int[] arr = new int[1000] ;
        System.out.println("Enter The Elements Of The Array") ;
        for(int i=0; i<size; i++){
            arr[i] = sc.nextInt() ;
        }
        System.out.println("Your Array is") ;
        for(int i=0; i<size; i++){
            System.out.print(arr[i]+ " ") ;
        }
        System.out.println("And the size of the array is ");
    } 
}
