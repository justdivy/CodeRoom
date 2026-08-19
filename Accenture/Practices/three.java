package Practices;

public class three {

    public static int passwordCheck(String str) {
        int n = str.length();
        if (n < 4)
            return -1;

        if (Character.isDigit(str.charAt(0)))
            return 0;
        boolean hasDigit = false, hasUpper = false;
        for (char c : str.toCharArray()) {
            if (c == ' ' || c == '/')
                return 0;
            if (Character.isDigit(c))
                hasDigit = true;
            if (Character.isUpperCase(c))
                hasUpper = true;
        }
        return (hasDigit && hasUpper) ? 1 : 0;

    }

    public static void main(String[] args) {
        System.out.println(passwordCheck("a1A76"));
        System.out.println(passwordCheck("a987 abC012"));

    }
}
