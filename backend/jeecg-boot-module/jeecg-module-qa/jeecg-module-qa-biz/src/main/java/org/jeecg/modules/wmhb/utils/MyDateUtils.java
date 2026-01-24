package org.jeecg.modules.wmhb.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class MyDateUtils {
    // 方法：获取某日期的起始时间（00:00:00）
    public static Date getStartOfDay(Date date) {
        LocalDateTime localDateTime = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime startOfDay = localDateTime.with(LocalTime.MIN);
        return Date.from(startOfDay.atZone(ZoneId.systemDefault()).toInstant());
    }

    // 方法：获取某日期的结束时间（23:59:59）
    public static Date getEndOfDay(Date date) {
        LocalDateTime localDateTime = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime endOfDay = localDateTime.with(LocalTime.MAX);
        return Date.from(endOfDay.atZone(ZoneId.systemDefault()).toInstant());
    }

    // 方法：将字符串转换为Date对象
    public static Date stringToDate(String dateString, String format) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        return dateFormat.parse(dateString);
    }

    public static String[] getFirstAndLastDay(String yearMonth) {
        // 解析年月字符串
        int year, month;
        if (yearMonth.contains("-")) {
            String[] parts = yearMonth.split("-");
            year = Integer.parseInt(parts[0]);
            month = Integer.parseInt(parts[1]);
        } else {
            year = Integer.parseInt(yearMonth.substring(0, 4));
            month = Integer.parseInt(yearMonth.substring(4, 6));
        }

        // 获取该月第一天
        LocalDate firstDay = LocalDate.of(year, month, 1);
        // 获取该月最后一天
        LocalDate lastDay = firstDay.plusMonths(1).minusDays(1);

        // 格式化输出
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return new String[]{
                firstDay.format(formatter),
                lastDay.format(formatter)
        };
    }
}
