public class forEachLoop {
    public static void main(String[] args) {
        int[][] arr = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 8, 7, 6 }
        };

        for (int i = 0; i < arr.length; i++) {
            for (int ele : arr[i]) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }
}
