package thkoeln.st.basics.exercise.E02Conditions;

import org.junit.Test;
import static org.junit.Assert.*;

public class GetNumberOfDaysBasedOnYearTest {

    @Test
    public void getNumberOfDaysBasedOnYearTest() {
        assertEquals(28, GetNumberOfDaysBasedOnYear.getNumberOfDaysBasedOnYear(2019, 2));
        assertEquals(30, GetNumberOfDaysBasedOnYear.getNumberOfDaysBasedOnYear(323, 11));
        assertEquals(29, GetNumberOfDaysBasedOnYear.getNumberOfDaysBasedOnYear(2016, 2));
        assertEquals(31, GetNumberOfDaysBasedOnYear.getNumberOfDaysBasedOnYear(2000, 10));
        assertEquals(28, GetNumberOfDaysBasedOnYear.getNumberOfDaysBasedOnYear(2100, 2));
        assertEquals(29, GetNumberOfDaysBasedOnYear.getNumberOfDaysBasedOnYear(2104, 2));
    }
}
