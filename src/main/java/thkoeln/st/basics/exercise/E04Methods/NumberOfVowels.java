package thkoeln.st.basics.exercise.E04Methods;

public class NumberOfVowels {

    // TODO Write a method called "numberOfVowels" to count all vowels in a string
    // The method takes one string as a parameter
    // The method needs to be static
     public static int numberOfVowels (String s1) {
        s1=s1.toLowerCase();
        int result=0;
        for (int i = 0; i <s1.length() ; i++) {
            char x=s1.charAt(i);
            if ((x =='e')||(x=='a')||(x=='i')||(x=='o')||(x=='u'))result++;
        }
        return result;
    }
    
}
