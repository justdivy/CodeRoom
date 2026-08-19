//find the row with maximum sum
public class maxSumOfRows {
    public static void main(String[] args) {
        int[][] arr = {
                { 1, 2, 3, 4 },
                { 4, 5, 6, 7 },
                { 12, 11, 13, 2 },
                { 14, 15, 9, 0 }
        };

        int SumOfRows = 0;
        int maxSumOfRows = arr[0][0];

        for (int i = 0; i < arr.length; i++) {

            SumOfRows = 0;

            for (int j = 0; j < arr[i].length; j++) {
                SumOfRows += arr[i][j];
            }
            if (SumOfRows > maxSumOfRows) {
                maxSumOfRows = SumOfRows;
            }
        }
        System.out.println(maxSumOfRows);

    }
}
