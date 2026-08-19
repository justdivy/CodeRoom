import java.util.ArrayList;

public class first {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);
        a.add(2);
        a.add(3);

        ArrayList<Integer> b = new ArrayList<>();
        b.add(5);
        b.add(6);
        b.add(7);

        ArrayList<Integer> c = new ArrayList<>();
        c.add(1);
        c.add(9);
        c.add(3);

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);

        // for (int i = 0; i < arr.size(); i++) {
        // for (int j = 0; j < arr.get(i).size(); j++) {
        // System.out.print(arr.get(i).get(j) + " ");
        // }
        // System.out.println();
        // }

        // Using forEach Loop
        for (ArrayList<Integer> list : arr) {
            for (int ele : list) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }
    }
}
