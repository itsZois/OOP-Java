//EnumBasics.java
public class EnumBasics {

    public static void main(String[] args) {
        DayOfWeek today = DayOfWeek.FRIDAY;
        System.out.println(today);              // FRIDAY
        System.out.println(today.ordinal());    // 4 (θέση, από το 0)

        DayOfWeek d = DayOfWeek.valueOf("MONDAY");
        System.out.println(d);                  // MONDAY

        // values(): όλες οι σταθερές, με τη σειρά δήλωσης
        for (DayOfWeek day : DayOfWeek.values()) {
            System.out.println(day);
        }

        // οι σταθερές enum μπαίνουν στα case ενός switch
        switch (today) {
            case SATURDAY, SUNDAY -> System.out.println("Σαββατοκύριακο");
            default -> System.out.println("Εργάσιμη");
        }
    }
}
