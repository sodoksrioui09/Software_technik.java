package thkoeln.st.basics.exercise.E02Conditions;

public class GetDayByNumber {

    // TODO return “Monday”, ... “Sunday” if dayNumber is 1, ..., 7, respectively, otherwise return "Not a valid day"
    public static String getDayByNumber(int dayNumber) {

        switch (dayNumber){
            case 1:return "Monday";
            case 2:return "Tuesday";
            case 3:return "Wednesday";
            case 4:return "Thursday";
            case 5:return "Friday";
            case 6:return "Saturday";
            case 7:return "Sunday";
            default:return "Not a valid day";

        }
        //throw new UnsupportedOperationException();
    }
}
