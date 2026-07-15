// Topic: Collections sort
// Definition: Collections.sort sorts a list.
// Explanation: It arranges values in ascending order by default.

import java.util.ArrayList;
import java.util.Collections;

public class P08_CollectionsSort {
    public static void main(String[] args) {
        ArrayList<Integer> scores = new ArrayList<>(); // Creates list.
        scores.add(88);
        scores.add(45);
        scores.add(92);

        Collections.sort(scores); // Sorts list.
        System.out.println(scores); // Prints sorted list.
    }
}

