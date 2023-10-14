package thkoeln.st.basics.exercise.E07Lists;

import java.util.List;
import java.util.Objects;

public class NumberOfClumps {
    /**
     * Say that a "clump" in an array is a series of 2 or more adjacent elements of the same value. Return the number of clumps in the given array.
     *
     * countClumps([1, 2, 2, 3, 4, 4]) → 2
     * countClumps([1, 1, 2, 1, 1]) → 2
     * countClumps([1, 1, 1, 1, 1]) → 1
     *
     * Source: https://codingbat.com/prob/p193817
     */
    public static int numberOfClumps(List<Integer> numbers) {
        int Count = 0;
        boolean inClump = false;

        for (int i = 1; i < numbers.size(); i++) {
            if ((numbers.get(i)== numbers.get(i -1 ))) {
                if (!inClump) {
                    inClump = true;
                    Count++;
                }
            } else {
                inClump = false;
            }
        }

        return Count;



        //throw new UnsupportedOperationException();
    }
}
