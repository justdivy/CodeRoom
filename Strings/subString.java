public class subString {
    static int findSubString(String txt, String pat) {

        int n = txt.length();
        int m = pat.length();

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            for (j = 0; j < m; j++) {
                if (txt.charAt(i + j) != pat.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                return i;
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        String txt = "RajSoniDivyanshVerma";
        String pat = "SoniDivy";
        System.out.println(findSubString(txt, pat));
    }
}
