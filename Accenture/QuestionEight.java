// Q8. Decimal to N-Base Notation
// Concept: Number Base Conversion
// Simple Explanation
// Ek decimal number ko kisi bhi base 'n' (2 se 36 tak) me convert karna hai, jaise binary/hex ki tarah — bas base
// variable hai. 10 se upar ke digits A,B,C... letters se represent hote hain.
// Approach (Step by Step)
// ● Number ko n se divide karte jao aur remainder note karte jao
// ● Remainder 10 se zyada ho to letter (A,B,C...) use karo
// ● Quotient 0 hone tak repeat karo
// ● Remainders ko reverse order me jodo — wahi answer hai
// Example
// Input: n=12, num=718
// 718/12 = 59 rem 10(A)
// 59/12 = 4 rem 11(B)
// 4/12 = 0 rem 4
// Output: 4BA

public class QuestionEight {
    public static String DecimalToNbase(int n, int num) {
        if (num == 0)
            return "0";
        String digits = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            int rem = num % n;
            sb.append(digits.charAt(rem));
            num = num / n;
        }
        return sb.reverse().toString();

    }

    public static void main(String[] args) {
        System.out.println(DecimalToNbase(12, 718));
    }
}
