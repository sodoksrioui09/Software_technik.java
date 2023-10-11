package thkoeln.st.basics.exercise.E03Loops;

import org.junit.Test;
import static org.junit.Assert.*;

public class ReverseStringTest {

    @Test
    public void reverseStringTest() {
        assertEquals("txetnoC dna edoC", ReverseString.reverseString("Code and Context"));
        assertEquals("erutcetihcrA", ReverseString.reverseString("Architecture"));
        assertEquals("ecneicS retupmoC", ReverseString.reverseString("Computer Science"));
    }
}
