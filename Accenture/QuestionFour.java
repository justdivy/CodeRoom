// Question 4: Find Count of Elements within Difference

// (Asked in Accenture OnCampus, previous year pattern)

// Problem Statement:
// You are given a function:

// int findCount(int arr[], int length, int num, int diff);

// The function accepts an integer array arr, its length, and two integer variables num and diff. Implement this function to find and return the number of elements of arr having an absolute difference of less than or equal to diff with num.

// Note: In case there is no element in arr whose absolute difference with num is less than or equal to diff, return -1.

// Example:

// Input:
// arr: 12 3 14 56 77 13
// num: 13
// diff: 2

// Output:
// 3

// Explanation:
// Elements of 'arr' having absolute difference <= 2 with 'num' (13) are:
// 12 → |12-13| = 1  ✓
// 3  → |3-13|  = 10 ✗
// 14 → |14-13| = 1  ✓
// 56 → |56-13| = 43 ✗
// 77 → |77-13| = 64 ✗
// 13 → |13-13| = 0  ✓ (agar 13 khud array me ho, wo bhi count hoga)

// Count = 3 (12, 14, 13)


import java.util.Scanner;

public class QuestionFour {

    public static int findCount(int arr[], int length, int num, int diff) {
        int count = 0;

        for (int i = 0; i < length; i++) {
            int absDiff = Math.abs(arr[i] - num);
            if (absDiff <= diff) {
                count++;
            }
        }
        if (count == 0)
            return -1;

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int[] arr = new int[length];

        for (int i = 0; i < length; i++)
            arr[i] = sc.nextInt();
        int num = sc.nextInt();
        int diff = sc.nextInt();

        System.out.println(findCount(arr, length, num, diff));

    }
}
