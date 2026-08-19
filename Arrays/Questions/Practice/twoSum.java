package Questions.Practice;

public class twoSum {
    public static void main(String args[]) {
        int[] arr = { 1, 2, 3, 4, 5 };
        int target = 9;

        for (int i = 0; i < arr.length; i++) {
            for(int j=i; j<arr.length; j++){
                if (arr[i] + arr[j] == target) {
                    System.out.println("The two numbers are: " + arr[i] + " and " + arr[j]);
                }
            }
        }

    }

}
