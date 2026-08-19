//Find out the minimumm elements out of all the maximum elements of each row

public class minimumInmax {
    public static void main(String[] args) {
        int[][] arr = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 1, 12, 13, 12 },
                { 12, 14, 50, 1 }
        };

        int minOfminimum = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int rowMax = arr[i][0];

            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > rowMax) {
                    rowMax = arr[i][j];
                }
            }
            System.out.println("Rows: " + i + " Maximum: " + rowMax);

            if (rowMax < minOfminimum) {
                minOfminimum = rowMax;
            }
        }
        System.out.println("The Minimum of Rows Maximums: " + minOfminimum);
    }

}
