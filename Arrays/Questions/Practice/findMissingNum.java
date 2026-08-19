//Find missing number in array of 1 to n

package Questions.Practice;

public class findMissingNum {
    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 5};
        int n = arr.length + 1;
        int sum = n * (n + 1) / 2;

        for (int i = 0; i < arr.length; i++) {
            sum -= arr[i];
        }
        System.out.print("The missing number is: " + sum);

    }
}
