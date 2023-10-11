package thkoeln.st.basics.exercise.E06Arrays;

import org.junit.Test;
import static org.junit.Assert.*;

public class AvgTest {

    @Test
    public void avgTest() {
        assertEquals(37d, Avg.avg(new int[]{ 20, 20, 30, 40, 50, 50, 50 }), 0.5d);
        assertEquals(0d, Avg.avg(new int[]{ }), 0.5d);
        assertEquals(6d, Avg.avg(new int[]{ 1, 1, 2, 6, 6, 10 , 10, 11}), 0.5d);
    }
}
