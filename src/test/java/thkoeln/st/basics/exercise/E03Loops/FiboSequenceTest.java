package thkoeln.st.basics.exercise.E03Loops;

import org.junit.Test;
import static org.junit.Assert.*;

public class FiboSequenceTest {

    @Test
    public void fiboSequenceTest() {
        assertEquals(0, FiboSequence.fiboSequence(0));
        assertEquals(1, FiboSequence.fiboSequence(1));
        assertEquals(1, FiboSequence.fiboSequence(2));
        assertEquals(21, FiboSequence.fiboSequence(8));
    }
}
