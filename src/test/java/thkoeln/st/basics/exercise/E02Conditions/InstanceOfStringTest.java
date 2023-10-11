package thkoeln.st.basics.exercise.E02Conditions;

import org.junit.Test;
import static org.junit.Assert.*;

public class InstanceOfStringTest {

    @Test
    public void instanceOfStringTest(){
        assertFalse(InstanceOfString.instanceOfString(new Integer(1)));
        assertTrue(InstanceOfString.instanceOfString("Hello"));
    }
}
