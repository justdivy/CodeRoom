package Practices;

public class four {
    public static int findCount(int[] arr, int num, int diff) {
        int count = 0;
        for (int x : arr) {
            if (Math.abs(x - num) <= diff)
                count++;

        }
        return count == 0 ? -1 : count;
    }

    public static void main(String[] args) {
        int[] arr = { 12, 3, 14, 56, 77, 13 };
        System.out.println(findCount(arr, 13, 2));

    }
}
