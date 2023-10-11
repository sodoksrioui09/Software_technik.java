package thkoeln.st.basics.exercise.E08Testing;

public class Factorial {
    //@TODO: write the corresponding tests in the Class src/test/java/thkoeln/st/basics/exercise/E08Testing/FactorialTest.java

    /**
     * This function calculates the the factorial (Fakultaet) of a given number n.
     * @param n
     * @return the factorial of n
     */
    public static long factorial(long n){
        if (n < 0) throw new ArithmeticException("factorial function is not defined for negative numbers");
        return n > 0 ? n*factorial(n-1) : 1;
    }

}
