package thkoeln.st.basics.exercise.E02Conditions;

import org.junit.Test;
import static org.junit.Assert.*;

public class GetCenterCharacterTest {

    @Test
    public void getCenterCharacterTest() {
        assertEquals("ak", GetCenterCharacter.getCenterCharacter("Cake"));
        assertEquals("a", GetCenterCharacter.getCenterCharacter("Train"));
        assertEquals("ab", GetCenterCharacter.getCenterCharacter("ab"));
        assertEquals("1", GetCenterCharacter.getCenterCharacter("1"));
    }
}
