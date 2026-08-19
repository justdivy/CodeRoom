// addition of 2D Arrays
public class basic {
    public static void main(String[] args) {
        int[][] arr = { { 18, 32, 34, 49 }, { 53, 64, 78, 80 }, { 11, 12, 13, 14 }, { 23, 19, 25, 31 } };
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                sum = sum + arr[i][j];
            }
             System.out.println(sum);
        }
        System.out.println(sum);
    }
}