import java.util.*;

public class LinearSearch2 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of Array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

       System.out.println("Enter the array elements: ");
       for(int i=0; i<n; i++){
        arr[i] = sc.nextInt();
       }

       System.out.print("Enter the target element: ");
       int target = sc.nextInt();


       for(int i=0; i<n; i++){
        if(arr[i] == target){
            System.out.println("Found at index: " + i + ", with value: " +arr[i]);
            return;
        }
       }
       System.out.print("Element not found--😭 ");
    }
}
