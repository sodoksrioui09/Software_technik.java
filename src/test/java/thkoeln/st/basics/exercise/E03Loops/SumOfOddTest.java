package thkoeln.st.basics.exercise.E03Loops;

import org.junit.Test;
import static org.junit.Assert.*;

public class SumOfOddTest {

    @Test
    public void sumOfOddTest() {
        assertEquals(9, SumOfOdd.sumOfOdd(5));
        assertEquals(0, SumOfOdd.sumOfOdd(0));
        assertEquals(169, SumOfOdd.sumOfOdd(25));
        assertEquals(2704, SumOfOdd.sumOfOdd(103));
    }
}
