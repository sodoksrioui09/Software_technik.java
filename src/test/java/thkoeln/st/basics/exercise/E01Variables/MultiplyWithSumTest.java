package thkoeln.st.basics.exercise.E01Variables;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class MultiplyWithSumTest {


    @Test
    public void multiplyWithSumTest() {
        assertEquals(16, MultiplyWithSum.multiplyWithSum(2, 3, 5));
        assertEquals(30, MultiplyWithSum.multiplyWithSum(5, 4, 2));
    }
}
