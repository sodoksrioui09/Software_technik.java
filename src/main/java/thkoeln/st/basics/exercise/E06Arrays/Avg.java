package thkoeln.st.basics.exercise.E06Arrays;

public class Avg {

    /**
     * Write a Java method to calculate the average value of array elements.
     *
     * Source: https://www.w3resource.com/java-exercises/array/java-array-exercise-4.php
     */
    public static double avg(int[] numbers) {
        if (numbers.length==0)return 0;
        int sum=0;
        for (int i = 0; i <numbers.length ; i++) {
            sum+=numbers[i];
        }
        double j = (double)sum / numbers.length;
         return j;
        // return Math.round(j);
        //throw new UnsupportedOperrtionException();
    }
}
