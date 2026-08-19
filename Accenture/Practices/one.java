package Practices;

public class one {
    public static int ratsFind(int r, int unit, int[] arr) {
        if (arr == null)
            return -1;

        int result = r * unit;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum >= result) {
                return i + 1;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 8, 3, 5, 7, 4, 1, 2 };
        System.out.println(ratsFind(7, 2, arr));
    }

}
