package thkoeln.st.basics.exercise.E07Lists;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Arrays;

public class NumberOfClumpsTest {

    @Test
    public void numberOfClumpsTest() {
        assertEquals(2, NumberOfClumps.numberOfClumps(new ArrayList<Integer>(Arrays.asList(1, 2, 2, 3, 4, 4))));
        assertEquals(2, NumberOfClumps.numberOfClumps(new ArrayList<Integer>(Arrays.asList(1, 1, 2, 1, 1))));
        assertEquals(1, NumberOfClumps.numberOfClumps(new ArrayList<Integer>(Arrays.asList(1, 1, 1, 1, 1))));
    }
}
