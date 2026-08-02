package PassingArraysToMethod;

public class PassingArraysToMethod {

    public static void change(int[] raj) {
        raj[1] = 100;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        System.out.println(arr[1]);
        change(arr);
        System.out.println(arr[1]);

    }
}
