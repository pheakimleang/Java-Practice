package Challenge;

public class CalcYearAndDayByMin {
        private static final int MIN_PER_HOUR = 60;
        private static final int HOURS_PER_DAY = 24;
        private static final int DAYS_PER_YEAR = 365;
        private static final int MIN_PER_DAY = HOURS_PER_DAY * MIN_PER_HOUR;
        private static final int MIN_PER_YEAR = MIN_PER_HOUR * HOURS_PER_DAY * DAYS_PER_YEAR;
        public static void main(String[] args) {
            printYearsAndDays(525600);
            printYearsAndDays(1051200);
            printYearsAndDays(561600);
        }
        public static void printYearsAndDays(long minutes) {
            if (minutes < 0) {
                System.out.println("Invalid Value");
                return;
            }
            long years = minutes / MIN_PER_YEAR;
            long days = (minutes % MIN_PER_YEAR) / MIN_PER_DAY;
            System.out.println(minutes + " min = " + years + " y and " + days + " d");
        }
}
