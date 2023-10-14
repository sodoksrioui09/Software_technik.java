package thkoeln.st.basics.exercise.E06Arrays;

public class ContainsValue {

    /**
     * Write a Java method to test if an integer array contains a specific value.
     *
     * Source: https://www.w3resource.com/java-exercises/array/java-array-exercise-5.php
     */
    public static boolean containsValue(int[] arr, int item) {
        for (int i = 0; i < arr.length ; i++) {
            if (arr[i]==item)return true;
        }
        return false;

        //throw new UnsupportedOperationException();
    }
}
