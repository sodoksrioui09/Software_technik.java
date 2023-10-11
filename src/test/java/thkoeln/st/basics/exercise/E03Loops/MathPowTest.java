package thkoeln.st.basics.exercise.E03Loops;

import org.junit.Test;
import static org.junit.Assert.*;

public class MathPowTest {

    @Test
    public void mathPowTest(){
        assertEquals(MathPow.mathPow(1,7), 1);
        assertEquals(MathPow.mathPow(7,0),1);
        assertEquals(MathPow.mathPow(3,3),27);
    }
}
