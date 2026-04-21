package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SearchEngineLogger {
    // Creates a log of all searches
    public static void main(String[] args) {

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Scanner scanner = new Scanner(System.in);
        boolean isDone = false;

        try {
            // Create a new 'logs.txt' file or append to existing
            BufferedWriter writer = new BufferedWriter(new FileWriter("logs.txt", true));
            writer.write(LocalDateTime.now().format(dtf) + " launch");
            writer.newLine();
            while (!isDone) {
                LocalDateTime now = LocalDateTime.now();
                System.out.println("Enter a search term (X to exit)");
                String userInput = scanner.nextLine();
                if (userInput.equals("X")) {
                    isDone = true;
                    writer.write(dtf.format(now) + " exit");
                } else {
                    writer.write(dtf.format(now) + " search : " + userInput);
                }
                writer.newLine();

            }
            writer.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}
