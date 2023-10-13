package thkoeln.st.basics.exercise.E03Loops;

public class FiboSequence {

    /**
     * Write a (non recursive) method that returns the nth element of the Fibonacci Sequence
     * The Fibonacci Sequence is the series of numbers: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34,...
     * The next number is found by adding up the two numbers before it.
     * Assume that indexes start at zero, e.g., fib(0) = 0, fib(1) = 1, ...
     *
     * Source: https://code-exercises.com/programming/medium/9/fibonacci-number
     */
    public static int fiboSequence(int n) {
        int count =1;
        int s0=0;
        int s1=1;
        int s2=0;
        if (n==0)return 0;
        else if (n==1) {
            return 1;
        }else {
            while (n > count) {

                s2 = s1 + s0;
                s0 = s1;
                s1 = s2;
                count++;

            }
            return s2;
        }
        //throw new UnsupportedOperationException();
    }
}
