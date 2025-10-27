package com.telligent.util;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;


/**
 * The class for String Utility
 * @author spothu
 * 29 Oct 2014
 */
public class DateUtil {


    public static void main(String[] args) throws ParseException {
        System.out.println(DateUtil.compareDates("15/01/2015", "14/01/2015"));
    }
    /**
     *
     *
     * @param dateStr1 Given Date
     * @param dateStr2 Current Date
     * @return
     * @throws ParseException
     */
    public static boolean compareDates(String dateStr1,String dateStr2) throws ParseException{
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        Date date1 = sdf.parse(dateStr1);
        Date date2 = sdf.parse(dateStr2);
        if(date1.compareTo(date2)>=0)
            return false;
        else
            return true;
    }

    public static Date setHoursToDate(Date date,int hours,int minutes) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, hours);
        calendar.set(Calendar.MINUTE, minutes);
        return calendar.getTime();
    }

    public static LocalDateTime addHoursToDate(String date,String time) {
        LocalDateTime dateTime=null;
        if (time != null && !time.isEmpty()) {

            String[] timeArray = time.split(":");
            Integer hours = Integer.parseInt(timeArray[0]);
            Integer minutes = Integer.parseInt(timeArray[1]);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // Changed to ISO format

            if (date != null && !date.isEmpty()) {
                LocalDate date1 = LocalDate.parse(date, formatter);

                LocalTime time1 = LocalTime.of(hours, minutes);
                dateTime = LocalDateTime.of(date1, time1);

            }
        }
        return dateTime;
    }

    public Timestamp checkDateNull(Date inputDate) {
        Timestamp result = inputDate != null ? new Timestamp(inputDate.getTime()) : null;
        return result;

    }


}
