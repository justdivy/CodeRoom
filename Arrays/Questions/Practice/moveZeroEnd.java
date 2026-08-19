//Move all zeros to end (keep order)

package Questions.Practice;

public class moveZeroEnd {
    public static void main(String args[]) {

        int[] arr = { 12, 0, 1, 0, 3, 12 };
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[count++] = arr[i];
            }
        }
        while (count < n) {
            arr[count++] = 0;
        }
        System.out.print("Array after operation: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}
