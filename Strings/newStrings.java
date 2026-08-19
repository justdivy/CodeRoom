public class newStrings {
    public static void main(String[] args) {
        String s = "DivyanshDivyDivyDivy";
        String b = "Divy";

        int count = 0;

        for (int i = 0; i < s.length() - b.length(); i++) {
            if (s.substring(i, i + b.length()).equals(b)) {
                count++;
            }
        }
        System.out.println("Count: " + count);
    }

}