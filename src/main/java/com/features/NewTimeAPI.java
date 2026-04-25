package com.features;

import java.text.DateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class NewTimeAPI {

    public static void main(String[] args) {
        Instant now = Instant.now();
        LocalDate ld = LocalDate.now();
        LocalDateTime ldt = LocalDateTime.now();

        OffsetTime ot = OffsetTime.now();
        OffsetDateTime odt = OffsetDateTime.now();

        System.out.println("---\nnow = " + now + "\nld = " + ld + "\nldt = " + ldt + "\not = " + ot + "\nodt = " + odt);

        ZonedDateTime zdt = ZonedDateTime.now();
        ZonedDateTime zdt2 = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        LocalDate ldfluent = LocalDate.now().minusDays(3).plusMonths(1);

        System.out.println("---\nzdt = "+zdt+"\nzdt2 = "+zdt2+"\nldfluent = "+ldfluent);

        Period p = Period.between(ld, ld.minusDays(3));
        Duration d = Duration.between(ld, ld.minusDays(3));


        System.out.println("---\np = "+p+"\nd = "+d);

        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate ddob = LocalDate.parse("13-07-1995", f);




    }
}
