public class NewTranspose {

    public static void main(String[] args) {

        int[][] arr = {
                {1, 2, 4, 5},
                {5, 8, 4, 2},
                {0, 9, 8, 3},
                {3, 4, 5, 6}
        };

        System.out.println("Original Matrix:");
        print(arr);

        // In-place transpose
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr[0].length; j++) {

                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        System.out.println("Transpose Matrix:");
        print(arr);
    }

    private static void print(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}