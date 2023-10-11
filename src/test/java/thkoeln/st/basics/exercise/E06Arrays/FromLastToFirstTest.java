package thkoeln.st.basics.exercise.E06Arrays;

import org.junit.Test;
import static org.junit.Assert.*;
import static junit.framework.TestCase.assertEquals;

public class FromLastToFirstTest {

    @Test
    public void fromLastToFirstTest() {
        int[] array1 = new int[]{ 20, 20, 30, 40, 50, 50, 50 };
        int[] reversedArray1 = FromLastToFirst.fromLastToFirst(array1);
        assertEquals(50, reversedArray1[1]);
        assertEquals(30, reversedArray1[4]);

        int[] array2 = new int[]{ 1, 1, 2, 6, 6, 10 , 10, 11};
        int[] reversedArray2 = FromLastToFirst.fromLastToFirst(array2);
        assertEquals(10, reversedArray2[1]);
        assertEquals(6, reversedArray2[4]);

        assertEquals(0, FromLastToFirst.fromLastToFirst(new int[]{ }).length);
    }
}
