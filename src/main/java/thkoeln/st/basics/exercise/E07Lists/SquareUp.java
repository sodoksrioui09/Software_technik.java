package thkoeln.st.basics.exercise.E07Lists;

import java.util.ArrayList;

public class SquareUp {
    /**
     * Given n>=0, create a list with length n*n with the following pattern, shown here for n=3 : {0, 0, 1,    0, 2, 1,    3, 2, 1} (spaces added to show the 3 groups).
     *
     * squareUp(3) → [0, 0, 1, 0, 2, 1, 3, 2, 1]
     * squareUp(2) → [0, 1, 2, 1]
     * squareUp(4) → [0, 0, 0, 1, 0, 0, 2, 1, 0, 3, 2, 1, 4, 3, 2, 1]
     *
     * Source: https://codingbat.com/prob/p155405
     */
    public static ArrayList<Integer> squareUp(int n) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            for (int j = n; j > 0; j--) {
                if (j <= i) {
                    result.add(j);
                } else {
                    result.add(0);
                }
            }
        }

        return result;


        //throw new UnsupportedOperationException();
    }
}
