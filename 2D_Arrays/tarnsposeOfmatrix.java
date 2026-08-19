//Transpose of a Matrix

public class tarnsposeOfmatrix {
    public static void main(String[] args) {
        int[][] arr = {
                { 1, 2, 4, 5 },
                { 5, 8, 4, 2 },
                { 0, 9, 8, 3 },
                { 3, 4, 5, 6 }
        };

        print(arr);

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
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
