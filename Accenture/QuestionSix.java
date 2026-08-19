// Q6. Large-Small Sum (Even-Odd Positions)
// Concept: Array Splitting + Sorting
// Simple Explanation
// Array ke even index (0,2,4...) wale elements ek group me, aur odd index (1,3,5...) wale doosre group me daalo.
// Even group ka 2nd largest, aur odd group ka 2nd smallest nikaalo, dono ka sum return karo.
// Approach (Step by Step)
// ● Index 0,2,4... ko 'even' list me daalo
// ● Index 1,3,5... ko 'odd' list me daalo
// ● even list ko sort karke 2nd largest nikaalo (descending me 2nd element)
// ● odd list ko sort karke 2nd smallest nikaalo (ascending me 2nd element)
// ● Dono ka sum return karo
// ● Array length <= 3 ho to 0 return karo
// Example
// Input: arr=[3,2,1,7,5,4]
// Even pos elements: 3,1,5 -> 2nd largest = 3
// Odd pos elements: 2,7,4 -> 2nd smallest = 4
// Output: 3+4=7

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class QuestionSix {
    public static int LargeSmallSum(int[] arr) {
        if (arr == null || arr.length <= 3)
            return 0;
        List<Integer> even = new ArrayList<>();
        List<Integer> odd = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0)
                even.add(arr[i]);
            else
                odd.add(arr[i]);
        }
        Collections.sort(even);
        Collections.sort(odd);

        int secondLargestEven = even.get(even.size() - 2);
        int secondLargestOdd = odd.get(1);
        return secondLargestEven + secondLargestOdd;

    }

    public static void main(String[] args) {
        int[] arr = { 3, 2, 1, 7, 5, 4 };
        System.out.println(LargeSmallSum(arr));

    }
}
