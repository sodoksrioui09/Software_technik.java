package thkoeln.st.basics.exercise.E06Arrays;

public class FindMissingNumber {

    /**
     * Write a Java method to find one missing number in an integer sequence. The sequence starts with 1 and ends with the highest number. There is only one number missing
     * Sequence [1,3,6,4,2,7] misses 5
     *
     * Source: https://www.w3resource.com/java-exercises/array/java-array-exercise-24.php
     */
    public static int findMissingNumber(int[] sequence) {
        int max=sequence[sequence.length-1];
        int sum=(max*(max+1))/2;
        int total=0;
        for (int i = 0; i <sequence.length ; i++) {
            total+=sequence[i];
        }

        return sum-total;
        //throw new UnsupportedOperationException();
    }
}
