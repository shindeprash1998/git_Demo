package module1program;

import java.time.LocalDateTime;

public class Timecheck {
    public static void main(String[] args) {

        // Present time
        LocalDateTime presentTime = LocalDateTime.now();
        System.out.println("Present Time: " + presentTime);

        // Future time (after 2 days and 3 hours)
        LocalDateTime futureTime = presentTime.plusDays(2).plusHours(3);
        System.out.println("Future Time: " + futureTime);

        // Past time (before 1 day and 5 hours)
        LocalDateTime pastTime = presentTime.minusDays(1).minusHours(5);
        System.out.println("Past Time: " + pastTime);
    }
}

