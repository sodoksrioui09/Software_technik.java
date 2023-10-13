package thkoeln.st.basics.exercise.E02Conditions;

public class GetNumberOfDaysBasedOnYear {

    // TODO return the number of days in a month based on the year. january counts as number 1
    public static int getNumberOfDaysBasedOnYear(int year, int month) {
        boolean test1=year%4==0;
        boolean test2=year%100==0;
        boolean test3=year%400==0;

        switch (month){
            case 1:return 31;
            case 2: if (test1&&!test2){
                return 29;
            } else if (test3&&test2) {
                return 29;
            }else return 28;

            case 3:return 31;
            case 4:return 30;
            case 5:return 31;
            case 6:return 30;
            case 7:return 31;
            case 8:return 31;
            case 9:return 30;
            case 10:return 31 ;
            case 11:return 30;
            case 12:return 31;
            default:return 0;

        }
        //throw new UnsupportedOperationException();

    }
}
