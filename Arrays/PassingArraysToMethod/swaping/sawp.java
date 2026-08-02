package PassingArraysToMethod.swaping;

public class sawp {
    public static void change(int[] raj) {
        raj[1] = 56;
    }

    public static void main(String[] args) {
        int a = 10;
        int b = 30;
        System.out.println(a + " " + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println(a + " " + b);

    }

}
