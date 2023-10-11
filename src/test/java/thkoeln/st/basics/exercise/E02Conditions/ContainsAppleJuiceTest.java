package thkoeln.st.basics.exercise.E02Conditions;

import org.junit.Test;
import static org.junit.Assert.*;

public class ContainsAppleJuiceTest {

    @Test
    public void containsAppleJuiceTest(){
        assertFalse(ContainsAppleJuice.containsAppleJuice("tastyLemonAde123"));
        assertTrue(ContainsAppleJuice.containsAppleJuice("tastyapplejuice123"));
        assertTrue(ContainsAppleJuice.containsAppleJuice("tastyApPlejuIce123"));
    }
}
