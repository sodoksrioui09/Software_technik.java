package thkoeln.st.basics.exercise.E03Loops;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculateCrossSumTest {

    @Test
    public void calculateCrossSumTest() {
        assertEquals(0, CalculateCrossSum.calculateCrossSum(0));
        assertEquals(4, CalculateCrossSum.calculateCrossSum(4));
        assertEquals(9, CalculateCrossSum.calculateCrossSum(342));
        assertEquals(9, CalculateCrossSum.calculateCrossSum(-342));
        assertEquals(24, CalculateCrossSum.calculateCrossSum(453453));
    }
}
