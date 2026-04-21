package com.pluralsight;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.TimeZone;

public class FormatDates {
    public static void main(String[] args) {
        LocalDateTime currentTime = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String todayDate = currentTime.format(formatter);
        System.out.println(todayDate);

        DateTimeFormatter dashFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String dashDate = currentTime.format(dashFormatter);
        System.out.println(dashDate);

        DateTimeFormatter wordsFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy");
        String dateInWords = currentTime.format(wordsFormatter);
        System.out.println(dateInWords);

        Date date = new Date();
        SimpleDateFormat requiredFormat = new SimpleDateFormat("EEEE, MMM, d, yyyy HH:mm 'in GMT'");
        requiredFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String gmtTime = requiredFormat.format(date);
        System.out.println(gmtTime);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("h:mm a 'on' dd-MMM-yyyy 'in local time zone'");
        String dateAndTime = currentTime.format(dateTimeFormatter);
        System.out.println(dateAndTime);

    }
}
