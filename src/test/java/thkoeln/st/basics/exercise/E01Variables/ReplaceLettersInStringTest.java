package thkoeln.st.basics.exercise.E01Variables;

import org.junit.Test;
import static org.junit.Assert.*;

public class ReplaceLettersInStringTest {
    @Test
    public void replaceLettersInStringTest() {
        assertEquals("c", ReplaceLettersInString.replaceLettersInString("a"));
        assertEquals("ccrcccdccrc", ReplaceLettersInString.replaceLettersInString("abracadabra"));
        assertEquals("", ReplaceLettersInString.replaceLettersInString(""));
        assertEquals("CccCccCcc", ReplaceLettersInString.replaceLettersInString("AbcCbaBac"));
    }

}
