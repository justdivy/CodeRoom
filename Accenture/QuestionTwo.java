// Question 2: Binary String Operations (AND/OR/XOR)

// (Asked in Accenture OnCampus, previous year pattern)

// Problem Statement:
// The Binary number system only uses two digits, 0 and 1, and a number written in this way is called a binary string. You are required to implement the following function:

// int OperationsBinaryString(char* str);

// The function accepts a string str as its argument. The string str consists of binary digits separated with an alphabet as follows:

// A denotes AND operation
// B denotes OR operation
// C denotes XOR operation

// You are required to calculate the result of the string str, scanning the string left to right, taking one operation at a time, and return the same.

// Notes:

// No order of priority of operations is required (simple left-to-right evaluation)
// Length of str is odd
// If str is NULL, return -1

// Example:

// Input: str = 1C0C1C1A0B1

// Output: 1

// Explanation:
// "1 XOR 0 XOR 1 XOR 1 AND 0 OR 1"
// Step by step (left to right):
// 1 XOR 0 = 1
// 1 XOR 1 = 0
// 0 XOR 1 = 1
// 1 AND 0 = 0
// 0 OR 1  = 1
// Result = 1
// Sample Input: str = 0C1A1B1C1C1B0A0
// Sample Output: 0

import java.util.Scanner;

public class QuestionTwo {

   public static int BinaryOperation(String str) {
      if (str == null)
         return -1;

      int result = str.charAt(0) - '0';

      for (int i = 1; i < str.length(); i += 2) {
         char operation = str.charAt(i);
         int nextDigit = str.charAt(i + 1) - '0';

         switch (operation) {
            case 'A':
               result = result & nextDigit;
               break;

            case 'B':
               result = result | nextDigit;
               break;

            case 'C':
               result = result ^ nextDigit;
               break;
         }
      }
      return result;

   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String str = sc.next();

      System.out.println(BinaryOperation(str));

   }
}
