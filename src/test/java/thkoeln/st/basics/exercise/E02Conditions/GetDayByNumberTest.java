package thkoeln.st.basics.exercise.E02Conditions;

import org.junit.Test;
import static org.junit.Assert.*;

public class GetDayByNumberTest {

    @Test
    public void getDayByNumberTest() {
        assertEquals("Wednesday", GetDayByNumber.getDayByNumber(3));
        assertEquals("Monday", GetDayByNumber.getDayByNumber(1));
        assertEquals("Not a valid day", GetDayByNumber.getDayByNumber(0));
    }
}
