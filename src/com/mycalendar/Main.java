/**
 *  Java program to demonstrate abstract class Calendar.
 */

package com.mycalendar;

import java.util.Calendar;

/**
 *  Main class.
 */
public class Main {

    // Main method to start java program.
    public static void main(String[] args) {

        // Creating an object of a class Calendar.
        Calendar calendar = Calendar.getInstance();

        // Set date to 18 days before.
        calendar.add(calendar.DATE, -18);

        // Printing date of 3 weeks ago to console.
        System.out.println("18 days ago was " + calendar.getTime()); //Output: 18 days ago was Thu
                                                                     // Feb 12 18:25:13 CET 2026

        // Getting calendar to current time.
        calendar = Calendar.getInstance();

        // Printing current date to console.
        System.out.println(calendar.getTime()); // Output: Mon Mar 02 18:36:56 CET 2026

        // Set date to 8 months before.
        calendar.add(calendar.MONTH, -8);

        // Printing date of 8 month ago to console.
        System.out.println("8 months ago was " + calendar.getTime()); //Output: 8 months ago was Wed
                                                                      // Jul 02 18:36:56 CEST 2025

        // Getting calendar to current time.
        calendar = Calendar.getInstance();

        // Set date to 5 years before.
        calendar.add(calendar.YEAR, -5);

        // Printing date of 3 weeks ago to console.
        System.out.println("5 years ago was " + calendar.getTime()); //Output: 5 years ago was Tue
                                                                     // Mar 02 18:39:10 CET 2021

    }
}