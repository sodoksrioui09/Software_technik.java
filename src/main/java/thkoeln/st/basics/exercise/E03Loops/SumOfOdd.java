package thkoeln.st.basics.exercise.E03Loops;

public class SumOfOdd {

    // TODO calculate the sum of all positive odd numbers up to a given number
    public static int sumOfOdd(int number) {
        int sum=0;
        int count=1;
        while (count<= number){
            if (count %2!=0)sum=sum+count;
            count++;
        }
        return sum;
        //throw new UnsupportedOperationException();
    }
}
