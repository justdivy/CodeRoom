public class StringBuilderDemo {
    public static void main(String[] args) {

        StringBuilder s = new StringBuilder(20);

        System.out.println(s.length() + " " + s.capacity());
        s.append("Divyansh");

        System.out.println(s.length() + " " + s.capacity());

        s.setCharAt(0, 'R');
        System.out.println(s);

        String t = s.toString();
        System.out.println(t);

    }
}
