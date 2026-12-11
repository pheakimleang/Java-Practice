package JavaStrongFoundation;

public class Main {
    public static void main(String[]args) {
        System.out.println(getDurationString(-3945));
        System.out.println(getDurationString(-65,45));
        System.out.println(getDurationString(65,145));
        //valid test
        System.out.println(getDurationString(65,45));
        System.out.println(getDurationString(3945));
    }
    public static String getDurationString(int seconds){
        if (seconds < 0){
            return "Invalid data for second (" + seconds + "), must be a positive Interger value";
        } else {
            int minutes = seconds/60;
//            return getDurationString(minutes,seconds);
            return getDurationString(seconds / 60,seconds % 60);
        }

//        int hours = minutes/60;
//        int remainingMinutes = minutes % 60;
//        int remainingSecond = seconds % 60;
//        return hours + "h " + remainingMinutes + "m " + remainingSecond + "s";
    }
    public static String getDurationString(int minutes,int seconds){
        if (minutes < 0){
            return "Invalid data for second (" + minutes + "), must be a positive interger value";
        }
        if (seconds < 0 || seconds > 59){
            return "Invalid data for second (" + seconds + "), must be between 0 and 59";
        }
        int hours = minutes/60;
        int remainingMinutes = minutes % 60;
        int remainingSecond = seconds % 60;
        return hours + "h " + remainingMinutes + "m " + remainingSecond + "s";
    }
}
