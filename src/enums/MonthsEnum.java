package enums;

public enum MonthsEnum {

    JANUARY(0, "January"),
    FEBRUARY(1, "February"),
    MARCH(2, "March"),
    APRIL(3, "April"),
    MAY(4, "May"),
    JUNE(5, "June"),
    JULY(6, "July"),
    AUGUST(7, "August"),
    SEPTEMBER(8, "September"),
    OCTOBER(9, "October"),
    NOVEMBER(10, "Number"),
    DECEMBER(16, "December");


    int id;
    String value;

    MonthsEnum(int id, String value) {
        this.id = id;
        this.value = value;
    }

    public static void main(String[] args) {
//        for (MonthsEnum monthsEnum : MonthsEnum.values()) {
//            System.out.print(monthsEnum);
//        }
       // System.out.println(MonthsEnum.DECEMBER.ordinal());
      //  System.out.println(MonthsEnum.DECEMBER.id);
        System.out.println(MonthsEnum.valueOf("JANUARY").value);
       // System.out.println(MonthsEnum.DECEMBER.name());
    }
}
