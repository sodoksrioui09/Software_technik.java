package thkoeln.st.basics.exercise.E06Arrays;

public class FromLastToFirst {

    /**
     * Write a Java method to reverse an array of integer values.
     *
     * Source: https://www.w3resource.com/java-exercises/array/java-array-exercise-11.php
     */
    public static int[] fromLastToFirst(int[] arr) {
        int[] arr2=new int[arr.length];
        int count= arr.length;
        for (int i = 0; i < count; i++) {
            arr2[i] = arr[count - 1-i];


        }

        return arr2;
        //throw new UnsupportedOperationException();
    }
}
