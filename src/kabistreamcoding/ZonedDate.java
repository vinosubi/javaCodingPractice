package kabistreamcoding;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZonedDate {
    public static void main(String[] args) {

        // Current date & time with system default zone
        ZonedDateTime now = ZonedDateTime.now();
        System.out.println("Current DateTime: " + now);

        // Specific time zone
        ZonedDateTime indiaTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("India Time: " + indiaTime);

        ZonedDateTime usTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        System.out.println("US Time: " + usTime);

    }
}
