// Q9. Move Hyphens to Front
// Concept: String Rearrangement
// Simple Explanation
// String me jitne bhi hyphen (-) hain unhe gin lo aur unhe string ke shuru me le aao, baaki letters apne order me piche
// rakh do.
// Approach (Step by Step)
// ● String ke har character ko check karo
// ● Agar hyphen mile to counter badhao, warna letters ko ek naye string me jodte jao
// ● Final answer = (hyphens count baar '-') + (baaki letters)
// Example
// Input: Move-Hyphens-to-Front
// 2 hyphens hain
// Output: --MoveHyphenstoFront

public class QuestionNine {
    public static String moveHyphen(String str) {
        if (str == null)
            return null;
        int hyphenCount = 0;
        StringBuilder letters = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c == '-')
                hyphenCount++;
            else
                letters.append(c);
        }
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < hyphenCount; i++)
            result.append('-');
        result.append(letters);
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(moveHyphen("Move-Hyphens-to-Front"));
    }
}
