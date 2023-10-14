package thkoeln.st.basics.exercise.E07Lists;

import java.util.List;

public class CanBalance {
    /**
     * Given a non-empty list, return true if there is a place to split the list so that the sum of the numbers on one side is equal to the sum of the numbers on the other side.
     *
     * canBalance([1, 1, 1, 2, 1]) → true
     * canBalance([2, 1, 1, 2, 1]) → false
     * canBalance([10, 10]) → true
     *
     * Source: https://codingbat.com/prob/p158767
     */
    public static boolean canBalance(List<Integer> numbers) {
        int sum=0;
        int Total=0;
        for (int number:numbers){
            Total+=number;
        }

        for (int num:numbers){
            sum+=num;
            if (sum==Total-sum){
                return true;
            }
        }
        return false;
        //throw new UnsupportedOperationException();
    }

}
