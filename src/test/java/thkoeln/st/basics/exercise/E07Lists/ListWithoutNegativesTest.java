package thkoeln.st.basics.exercise.E07Lists;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

import static junit.framework.TestCase.assertTrue;
import static org.junit.Assert.assertFalse;

public class ListWithoutNegativesTest {

    @Test
    public void listWithoutNegativesTest() {
        int[] values = new int[] { -4, 8, 6, -5, 6, -2, 1, 2, 3, -11 };
        List<Integer> filteredList = ListWithoutNegatives.listWithoutNegatives(values);

        for (int value : values) {
            if (value >= 0) {
                assertTrue(filteredList.contains(value));
            } else {
                assertFalse(filteredList.contains(value));
            }
        }
    }
}
