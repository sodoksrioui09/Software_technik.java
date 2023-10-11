package thkoeln.st.basics.exercise.E01Variables;

import org.junit.Test;

import static org.junit.Assert.*;

public class FalseIfTrueTest {


    @Test
    public void falseIfTrueTest() {
        assertFalse(FalseIfTrue.falseIfTrue(true));
        assertTrue(FalseIfTrue.falseIfTrue(false));
    }

}
