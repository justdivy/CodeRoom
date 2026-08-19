package Practices;

public class two {

    public static int binaryStringsOp(String str) {
        if (str == null || str.length() == 0)
            return -1;

        int result = str.charAt(0) - '0';
        for (int i = 1; i < str.length(); i += 2) {
            char op = str.charAt(i);
            int next = str.charAt(i + 1) - '0';

            switch (op) {
                case 'A':
                    result = result & next;
                    break;
                case 'B':
                    result = result | next;
                    break;
                case 'C':
                    result = result ^ next;
                    break;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(binaryStringsOp("1C0C1C1A0B1"));
    }
}
