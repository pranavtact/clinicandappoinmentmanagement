package com.airtribe.meditrack.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import com.airtribe.meditrack.constants.Constants;

/**
 * DateUtil - Utility class for date operations
 */
public class DateUtil {
    
    // Private constructor
    private DateUtil() {
        throw new UnsupportedOperationException("DateUtil is a utility class");
    }
    
    /**
     * Format LocalDateTime to string
     * @param dateTime DateTime to format
     * @return Formatted string
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Constants.DATE_TIME_FORMAT);
        return dateTime.format(formatter);
    }
    
    /**
     * Parse string to LocalDateTime
     * @param dateTimeStr String to parse
     * @return LocalDateTime object
     * @throws DateTimeParseException if parsing fails
     */
    public static LocalDateTime parseDateTime(String dateTimeStr) throws DateTimeParseException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Constants.DATE_TIME_FORMAT);
        return LocalDateTime.parse(dateTimeStr, formatter);
    }
    
    /**
     * Check if date is in the future
     * @param dateTime DateTime to check
     * @return true if in future
     */
    public static boolean isFuture(LocalDateTime dateTime) {
        return dateTime.isAfter(LocalDateTime.now());
    }
    
    /**
     * Check if date is in the past
     * @param dateTime DateTime to check
     * @return true if in past
     */
    public static boolean isPast(LocalDateTime dateTime) {
        return dateTime.isBefore(LocalDateTime.now());
    }
    
    /**
     * Get current date time formatted
     * @return Current datetime as string
     */
    public static String getCurrentDateTime() {
        return formatDateTime(LocalDateTime.now());
    }
    
    /**
     * Add hours to current time
     * @param hours Hours to add
     * @return Future datetime
     */
    public static LocalDateTime addHours(int hours) {
        return LocalDateTime.now().plusHours(hours);
    }
    
    /**
     * Add days to current time
     * @param days Days to add
     * @return Future datetime
     */
    public static LocalDateTime addDays(int days) {
        return LocalDateTime.now().plusDays(days);
    }
}
