package thkoeln.st.basics.exercise.E03Loops;

public class ReverseString {
    // TODO reverse a string
    public static String reverseString(String str) {

        String reversed="";
        for (int i = 0; i < str.length(); i++) {
            reversed=str.charAt(i)+reversed;
        }
        return reversed;

        //throw new UnsupportedOperationException();
    }
}
