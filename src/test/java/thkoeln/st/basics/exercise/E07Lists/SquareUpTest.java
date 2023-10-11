package thkoeln.st.basics.exercise.E07Lists;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Arrays;

public class SquareUpTest {

    @Test
    public void squareUpTest() {
        assertEquals(new ArrayList<Integer>(Arrays.asList(0, 0, 1, 0, 2, 1, 3, 2, 1)),
                SquareUp.squareUp(3));

        assertEquals(new ArrayList<Integer>(Arrays.asList(0, 1, 2, 1)),
                SquareUp.squareUp(2));

        assertEquals(new ArrayList<Integer>(Arrays.asList(0, 0, 0, 1, 0, 0, 2, 1, 0, 3, 2, 1, 4, 3, 2, 1)),
                SquareUp.squareUp(4));
    }
}
