// Sum of all elements

package Questions.Practice;

public class sumOfArrary {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        int sum = arr[0];

        int n = arr.length;

        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
        }
        System.out.println("Sum of Array: " + sum);
    }
}
