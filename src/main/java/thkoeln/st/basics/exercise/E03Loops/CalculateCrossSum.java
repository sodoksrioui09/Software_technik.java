package thkoeln.st.basics.exercise.E03Loops;

public class CalculateCrossSum {
    // TODO calculate the cross sum of the number (sum of digits)
    public static int calculateCrossSum(int number) {
        int sum=0;
        while (number/10 !=0){
            sum+=Math.abs(number%10);
            number=number/10;

            }
             sum+=Math.abs(number%10);

        return sum;
        //throw new supportedOperationException();
    }
}
