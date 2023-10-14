package thkoeln.st.basics.exercise.E07Lists;

import java.util.*;

public class ListWithoutNegatives {

    /**
     * Write a Java method returning a list which contains only the positive elements of an given array of integers. Zero is considered positive
     */
    public static List<Integer> listWithoutNegatives(int[] numbers) {
        ArrayList<Integer> cars = new ArrayList<Integer>();
        for (int num:numbers){
            if(num>=0)cars.add(num);
        }
        return cars;
        //throw new UnsupportedOperationException();
    }
}
