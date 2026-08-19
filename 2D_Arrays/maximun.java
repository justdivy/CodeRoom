//find the maximum value of given array
public class maximun {
    public static void main(String[] args) {
        int[][] arr = {
                { 12, 13, 14, 15 },
                { 14, 15, 16, 17 },
                { 19, 02, 50, 31 }
        };

        int max = arr[0][0];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }
        System.out.println("Maximum Number is: " + max);
    }
}
