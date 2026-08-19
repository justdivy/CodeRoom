// Question 1: Rat Count House

// (Asked in Accenture OnCampus, previous year pattern)

// Problem Statement:
// The function accepts two positive integers r and unit, and a positive integer array arr of size n as its arguments. r represents the number of rats present in an area, unit is the amount of food each rat consumes, and each ith element of array arr represents the amount of food present in house number i+1, where 0 <= i < n.

// You need to find and return the minimum number of houses (counted from the start) required to gather enough food to feed all the rats.

// Notes:

// Return -1 if the array is null
// Return 0 if the total amount of food from all houses is not sufficient for all the rats
// Computed values lie within integer range

// Example:
// Input:
// r: 7
// unit: 2
// n: 8
// arr: 2 8 3 5 7 4 1 2

// Output:
// 4

// Explanation:
// Total food required = r * unit = 7 * 2 = 14
// Food in first 4 houses = 2+8+3+5 = 18 (>= 14)
// First 3 houses = 2+8+3 = 13 (< 14, not enough)
// So minimum houses needed = 4

import java.util.Scanner;

class QuestionOne {
    public static int ratCountHouse(int r, int unit, int[] arr) {
        if (arr == null) {
            return -1;
        }

        int totalNeeded = r * unit;
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum >= totalNeeded) {
                return i + 1;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int unit = sc.nextInt();
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        System.out.println(ratCountHouse(r, unit, arr));
    }

}