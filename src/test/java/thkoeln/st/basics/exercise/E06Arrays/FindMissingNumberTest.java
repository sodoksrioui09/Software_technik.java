package thkoeln.st.basics.exercise.E06Arrays;

import org.junit.Test;
import static org.junit.Assert.*;
public class FindMissingNumberTest {

    @Test
    public void findMissingNumberTest() {
        assertEquals(5, FindMissingNumber.findMissingNumber(new int[]{ 1, 3, 6, 4, 2, 7 }));
        assertEquals(3, FindMissingNumber.findMissingNumber(new int[]{ 1, 5, 2, 4, 6 }));
        assertEquals(8, FindMissingNumber.findMissingNumber(new int[]{ 1, 5, 2, 4, 3, 6, 10, 7, 9, 11 }));
    }
}
