package thkoeln.st.basics.exercise.E08Testing;

//TODO: write the threee specified tests for the Class src/main/java/thkoeln/st/basics/exercise/E08Testing/Factorial.java

import org.junit.Test;
import thkoeln.st.basics.exercise.E03Loops.CalculateCrossSum;

import static org.junit.Assert.assertEquals;

public class FactorialTest {

    //@TODO: write a test for the factorial-function for n=2, n=5 and n=7

    //@TODO: write a test for the factorial-function for n=0

    //@TODO write a test for the factorial-function for n=-1

    @Test
    public void testFactorial2() {
        long result = Factorial.factorial(2);
        assertEquals(2, result);


    }
    @Test
    public void testFactorial5() {
        long result = Factorial.factorial(5);
        assertEquals(120, result);


    }@Test
    public void testFactorial7() {
        long result = Factorial.factorial(7);
        assertEquals(5040, result);


    }@Test
    public void testFactorial0() {
        long result = Factorial.factorial(0);
        assertEquals(1, result);


    }
    @Test(expected = ArithmeticException.class)
    public void testFactorial() {
        Factorial.factorial(-1);
    }
}
