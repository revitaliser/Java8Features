package enums;

public enum DaysEnum {
    //Local Data Base for our project
    SUNDAY(0, "Sunday"),
    MONDAY(1, "Monday"),
    TUESDAY(2, "Tuesday"),
    WEDNESDAY(3, "Wednesday"),
    THURSDAY(4, "Thursday"),
    FRIDAY(5, "Friday"),
    SATURDAY(6, "Saturday");
    int id;
    String value;
    DaysEnum(int id, String value) {
        this.id = id;
        this.value = value;
    }

    public static void main(String[] args) {
        for(DaysEnum daysEnum : DaysEnum.values()) {
            System.out.println(daysEnum);
        }
        System.out.println(DaysEnum.valueOf("SUNDAY").id);
        System.out.println(DaysEnum.MONDAY.value);
    }
}
//enum is a special kind of class
// class DaysEnum extends enum
// public enum DaysEnum = public class DaysEnum extends enum