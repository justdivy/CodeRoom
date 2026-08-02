package PassingArraysToMethod.swaping;

public class swap2 {

    public static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
    }
    public static void main(String[] args){
        int[] a = {10};
        int[] b = {20};
        System.out.println(a[0]+" "+b[0]);

    }
}
