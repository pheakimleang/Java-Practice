package AutoBoxing_Unboxing.ENUM;

import java.util.Random;

public class EnumBasic {
    public static void main(String[]haha){
        DayOfTheWeek allWeek = DayOfTheWeek.TUES;

        System.out.println(DayOfTheWeek.FRI + " " +
                DayOfTheWeek.FRI.name() + " " +
                DayOfTheWeek.FRI.ordinal());

        for(int i = 0; i < 100; i++){
            allWeek = getRandom();
        switchDayOfWeek(allWeek);
        }
        for (Topping topping : Topping.values()){
            System.out.println(topping.name() + " : " + topping.getPrice());
        }
    }

    public static void switchDayOfWeek (DayOfTheWeek weekDay){
        int weekDayInteger = weekDay.ordinal() + 1;

        switch (weekDay){
            case WED -> System.out.println("Wednesday is Day " + weekDayInteger);
            case SAT -> System.out.println("Saturdat is Day " + weekDayInteger);
            default -> System.out.println(weekDay.name().charAt(0) +
                    weekDay.name().substring(1).toLowerCase() +
                    "day is Day " + weekDayInteger);
        }

    }

    public static DayOfTheWeek getRandom (){
        int randomOrdinal = new Random().nextInt(6 + 1);
        DayOfTheWeek[] allDay = DayOfTheWeek.values();
        return allDay[randomOrdinal];
    }
}
