package j2searching;
import java.util.*;

public class linearsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[1000];
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        System.out.println("Enter the elements:");
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the number to search:");
        int ele = sc.nextInt();
        boolean found = false;
        for(int i = 0; i < size; i++){
            if(arr[i] == ele){
                found = true;
                System.out.println("Element found at index " + i);
                break;
            }
        }
        if(!found){
            System.out.println("The item is not present in the array.");
        }
        sc.close();
    }
}