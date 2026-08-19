package Practices;

public class five {
    public static int differenceSum(int n, int m) {
        int divSum = 0;
        int nonDivSum = 0;

        for (int i = 0; i <= m; i++) {
            if (i % n == 0)
                divSum = divSum + i;
            else
                nonDivSum = nonDivSum + i;
        }
        return nonDivSum - divSum;
    }

    public static void main(String[] args) {
        System.out.println(differenceSum(4, 20));
    }
}
