package Practices;

public class Seven {
    public static int productOfSum(int[] arr, int sum) {
        if (arr == null || arr.length < 2)
            return -1;

        int[] a = arr.clone();
        if (a[0] + a[1] <= sum)
            return a[0] * a[1];
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 9, 6 };
        System.out.println(productOfSum(arr, 4));

    }
}
