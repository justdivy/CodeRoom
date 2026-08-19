// Q5. Difference of Sums (Divisible vs Non-Divisible)
// Concept: Math / Loops
// Simple Explanation
// 1 se m tak ke saare numbers me se jo n se divide nahi hote unka sum nikalo, aur jo divide hote hain unka sum
// nikalo. Fir dono ka difference return karo (non-divisible sum - divisible sum).
// Approach (Step by Step)
// ● 1 se m tak loop chalao
// ● Agar number n se divisible hai to divSum me jodo, warna nonDivSum me
// ● Answer = nonDivSum - divSum
// Example
// Input: n=4, m=20
// Divisible sum = 4+8+12+16+20 = 60
// Non-divisible sum = 150
// Output: 150-60 = 90

public class QuestionFive {

    public static int isDiffernce(int n, int m) {
        int divSum = 0;
        int nonDivSum = 0;

        for (int i = 0; i <= m; i++) {
            if (i % n == 0)
                divSum = divSum + i;
            else
                nonDivSum = nonDivSum + i;
        }
        return nonDivSum - divSum;
    }

    public static void main(String[] args) {
        System.out.println(isDiffernce(4, 20));
    }
}
