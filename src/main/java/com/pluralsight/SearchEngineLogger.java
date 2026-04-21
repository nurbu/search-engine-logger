package com.pluralsight;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SearchEngineLogger {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println(dtf.format(now));

        boolean isDone = false;
        while (!isDone) {
            try {
                
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
