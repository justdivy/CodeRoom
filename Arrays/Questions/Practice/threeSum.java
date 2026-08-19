package Questions.Practice;

public class threeSum {
    public static void main(String args[]) {
        int[] arr = { 1, 2, 3, 4, 5 };
        int target = 9;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                for (int k = j; k < n; k++) {
                    if (arr[i] + arr[j] + arr[k] == target) {
                        System.out.println("The Number are: " + arr[i] + " and " + arr[j] + " and " + arr[k] + " = " + target);
                    }
                }
            }
        }
    }

}
