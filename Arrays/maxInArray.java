public class maxInArray {
    public static void main(String args[]) {
        int arr[] = { 1, 1, 1, 1, 1};
        // int max = arr[0];
        int n = arr.length;

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max)
                max = arr[i];
        }

        int smax = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > smax && arr[i] != max)
                smax = arr[i];
        }
        System.out.println("The maximum value is: " + max);
        System.out.println("The second maximum value is: " + smax);
    }
}
