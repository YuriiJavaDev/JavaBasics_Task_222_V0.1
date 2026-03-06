package com.yurii.pavlenko;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Project management deadline utility.
 * Description: Calculates the number of days between the current date and a project deadline.
 */
public class Solution {

    public static void main(String[] args) {
        // Capture today's date from the system clock
        LocalDate today = LocalDate.now();

        // Define the project deadline:
        LocalDate projectDeadline = LocalDate.of(2027, 5, 15);

        // Calculate the exact number of days between today and the deadline
        // ChronoUnit.DAYS.between takes (start, end) and returns a long value
        long daysRemaining = ChronoUnit.DAYS.between(today, projectDeadline);

        // Display the status for the project team
        System.out.println("Today's date: " + today);
        System.out.println("Deadline date: " + projectDeadline);
        System.out.println("Days remaining: " + daysRemaining);
    }
}