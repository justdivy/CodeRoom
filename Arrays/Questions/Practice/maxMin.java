//Find max/min element in array

package Questions.Practice;

public class maxMin {
    public static void main(String[] args) {
        int[] arr = { 1, 5, 5, 6, 8, 12, 15 };
        int max = arr[0];
        int min = arr[0];

        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        min = max;
        for (int i = 0; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];

            }
        }

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}
