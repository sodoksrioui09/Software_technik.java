package thkoeln.st.basics.exercise.E06Arrays;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class ContainsValueTest {

    @Test
    public void containsValueTest() {
        assertTrue(ContainsValue.containsValue(new int[]{ 20, 20, 30, 40, 50, 50, 50 }, 20));
        assertFalse(ContainsValue.containsValue(new int[]{ }, 24));
        assertFalse(ContainsValue.containsValue(new int[]{ 1, 1, 2, 6, 6, 10 , 10, 11}, 22));
    }
}
