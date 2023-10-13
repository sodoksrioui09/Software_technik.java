package thkoeln.st.basics.exercise.E01Variables;

public class ReplaceLettersInString {

    // TODO replace all occurrences of "a" in the string by "b", and then all "b" by "c". The method
    // should  be case-sensitive!
    // Hint: Use the method string.replace
    public static String replaceLettersInString(String string1) {
        string1=    string1.replace('A', 'B');
        string1= string1.replace('B', 'C');

        string1= string1.replace('a', 'b');
        string1= string1.replace('b','c');
        return string1;
        //throw new UnsupportedOperationException();
    }
}
