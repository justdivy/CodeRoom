// Q7. Product of Smallest Pair
// Concept: Sorting + Greedy
// Simple Explanation
// Array me se do sabse chhote elements chuno jinka sum diye gaye 'sum' se kam ya barabar ho, fir unka product
// return karo.
// Approach (Step by Step)
// ● Array ko sort karo
// ● Sabse chhote do elements ka sum check karo (agar equal hain to teesre ke saath bhi try karo)
// ● Agar sum <= given sum hai to product return karo
// ● Agar koi pair na mile to 0, agar array size < 2 ho to -1
// Example
// Input: sum=9, arr=[5,2,4,3,9,7,1]
// Sorted: 1,2,3,4,5,7,9 -> pair (1,2), sum=3<=9
// Output: 1*2=2

import java.util.Arrays;

class QuestionSeven {
    public static int productOfSum(int[] arr, int sum) {
        if (arr == null || arr.length < 2)
            return -1;

        // Arrays.sort(arr);

        // for (int i = 0; i < arr.length; i++) {
        // for (int j = 0; j < arr.length; j++) {
        // if (arr[i] + arr[j] <= sum) {
        // return arr[i] * arr[j];
        // }
        // }
        // }
        // return 0;
        int[] a = arr.clone();
        Arrays.sort(a);

        if (a[0] + a[1] <= sum)
            return a[0] * a[1];
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = { 5, 2, 4, 3, 9, 7, 1 };
        System.out.println(productOfSum(arr, 9));

    }
}