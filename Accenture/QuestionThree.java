// Question 3: Password Checker

// (Asked in Accenture OnCampus, previous year pattern)

// Problem Statement:
// You are given a function:

// int CheckPassword(char str[], int n);

// The function accepts a string str of size n as an argument. Implement the function which returns 1 if the given string str is a valid password, else return 0.

// str is a valid password if it satisfies all the below conditions:

// At least 4 characters
// At least one numeric digit
// At least one capital letter
// Must not have space or slash (/)
// Starting character must not be a number

// Assumption: Input string will not be empty.

// Example:

// Input 1: aA1_67
// Output 1: 1
// (4+ chars ✓, has digit ✓, has capital 'A' ✓, no space/slash ✓, doesn't start with number ✓)

// Input 2: a987 abC012
// Output 2: 0
// (has a space, so invalid — even though other conditions might pass)

import java.util.Scanner;

public class QuestionThree {

    public static int checkPassword(String str, int n) {
        if (n < 4)
            return 0;

        if (Character.isDigit(str.charAt(0)))
            return 0;

        boolean hasDigit = false;
        boolean hasCapital = false;

        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);

            if (ch == ' ' || ch == '/')
                return 0;

            if (Character.isDigit(ch))
                hasDigit = true;
            if (Character.isUpperCase(ch))
                hasCapital = true;
        }

        if (hasDigit && hasCapital)
            return 1;
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(checkPassword(str, str.length()));

    }
}
