package thkoeln.st.basics.exercise.E02Conditions;

public class ContainsAppleJuice {

    //TODO return true if the given String contains the word "applejuice" (not case sensitive), else false
    public static boolean containsAppleJuice(String s){
        s=s.toLowerCase();

        return s.contains("applejuice");
        //throw new UnsupportedOperationException();
    }
}
