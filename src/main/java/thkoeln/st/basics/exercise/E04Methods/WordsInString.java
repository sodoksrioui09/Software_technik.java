package thkoeln.st.basics.exercise.E04Methods;

public class WordsInString {

    // TODO Write a method called "wordsInString" to count all words in a string
    // The method takes one string as a parameter
    // The method needs to be stat
    public static int wordsInString(String s1){
        String[] araay=s1.trim().split("\\s+");

        return araay.length ;

    }

}
