package thkoeln.st.basics.exercise.E02Conditions;

public class GetCenterCharacter {

    /**
     * TODO Write a method to display the middle character of a string
     *   hint: If the length of the string is odd there will be one middle characters
     *   hint: If the length of the string is even there will be two middle character
     *   hint: Use string.substring(int from, int to) to cut a string out of a string
     */
    public static String getCenterCharacter(String string) {

        int length= string.length();
        int mid= length/2;
        boolean odd=(length %2)==0;
        if (odd){
            return string.substring(mid-1,mid+1);

        }
        return string.substring(mid,mid+1);

        //throw new UnsupportedOperationException();
    }

}
