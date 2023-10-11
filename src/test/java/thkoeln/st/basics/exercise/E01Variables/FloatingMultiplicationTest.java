package thkoeln.st.basics.exercise.E01Variables;

import org.junit.Test;
import static org.junit.Assert.*;

public class FloatingMultiplicationTest {

    @Test
    public void floatingMultiplicationTest() {
        assertEquals(6.25f, FloatingMultiplication.floatingMultiplication(2.5f, 2.5f),0.01f);
        assertEquals(62.5f, FloatingMultiplication.floatingMultiplication(2.5f, 25),0.01f);
    }
}
