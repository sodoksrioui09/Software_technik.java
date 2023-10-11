package thkoeln.st.basics.exercise.E07Lists;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.assertFalse;

public class CanBalanceTest {

    @Test
    public void canBalanceTest() {
        assertTrue(CanBalance.canBalance(new ArrayList<Integer>(Arrays.asList(1, 1, 1, 2, 1))));
        assertFalse(CanBalance.canBalance(new ArrayList<Integer>(Arrays.asList(2, 1, 1, 2, 1))));
        assertTrue(CanBalance.canBalance(new ArrayList<Integer>(Arrays.asList(10, 10))));
        assertFalse(CanBalance.canBalance(new ArrayList<Integer>(Arrays.asList(2))));
    }
}
