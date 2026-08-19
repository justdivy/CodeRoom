//Check if array is sorted

package Questions.Practice;

public class ifArraySorted {
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;

    }

    public static void main(String args[]) {
        int[] arr = { 1, 2, 9, 4, 5, 6, 7, 8 };

        if (isSorted(arr)) {
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println("\nArray is sorted");
        } else {
            System.out.println("Array is NOT sorted");
        }
    }
}
