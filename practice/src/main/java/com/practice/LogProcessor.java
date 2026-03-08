package com.practice;

import java.util.*;

public class LogProcessor {

    public static List<List<String>> extractErrorLogs(List<List<String>> logs) {

        // Filter logs where status is ERROR or CRITICAL
        List<List<String>> filtered = new ArrayList<>();

        for (List<String> log : logs) {
            String status = log.get(2);
            if (status.equals("ERROR") || status.equals("CRITICAL")) {
                filtered.add(log);
            }
        }

        // Stable sort using Collections.sort (TimSort is stable in Java)
        Collections.sort(filtered, new Comparator<List<String>>() {
            @Override
            public int compare(List<String> l1, List<String> l2) {

                int dateCompare = compareDate(l1.get(0), l2.get(0));
                if (dateCompare != 0) {
                    return dateCompare;
                }

                return compareTime(l1.get(1), l2.get(1));
            }
        });

        return filtered;
    }

    private static int compareDate(String d1, String d2) {

        String[] date1 = d1.split("-");
        String[] date2 = d2.split("-");

        int day1 = Integer.parseInt(date1[0]);
        int month1 = Integer.parseInt(date1[1]);
        int year1 = Integer.parseInt(date1[2]);

        int day2 = Integer.parseInt(date2[0]);
        int month2 = Integer.parseInt(date2[1]);
        int year2 = Integer.parseInt(date2[2]);

        if (year1 != year2) return year1 - year2;
        if (month1 != month2) return month1 - month2;
        return day1 - day2;
    }

    private static int compareTime(String t1, String t2) {

        String[] time1 = t1.split(":");
        String[] time2 = t2.split(":");

        int hour1 = Integer.parseInt(time1[0]);
        int minute1 = Integer.parseInt(time1[1]);

        int hour2 = Integer.parseInt(time2[0]);
        int minute2 = Integer.parseInt(time2[1]);

        if (hour1 != hour2) return hour1 - hour2;
        return minute1 - minute2;
    }

    // Sample main method for testing
    public static void main(String[] args) {

        List<List<String>> input = Arrays.asList(
                Arrays.asList("02-01-2023","1:30","ERROR","failed"),
                Arrays.asList("01-01-2023","04:00","INFO","established"),
                Arrays.asList("01-01-2023","14:00","CRITICAL","server down")
        );

        List<List<String>> result = extractErrorLogs(input);

        for (List<String> log : result) {
            System.out.println(log);
        }
    }
}
