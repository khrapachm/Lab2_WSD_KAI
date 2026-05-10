package com.mycompany.lab2_wsd;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Lab2_2_WSD {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String originalText = "In the year 2023, the company produced 1500 units of product A.\n" +
                              "Product B saw a decrease in sales by -450 units compared to 2022.\n" +
                              "We expect the next 5 years to bring at least 10 new innovations.\n" +
                              "Total number of active developers is 42.";

        System.out.println("\n--- Original text ---");
        System.out.println(originalText);
        System.out.println("-----------------------------------------\n");

        int sum = 0;
        StringBuilder extractedNumbers = new StringBuilder();
        
        Pattern pattern = Pattern.compile("-?\\b\\d+\\b");
        Matcher matcher = pattern.matcher(originalText);

        while (matcher.find()) {
            String numberStr = matcher.group();
            extractedNumbers.append(numberStr).append(", ");
            sum += Integer.parseInt(numberStr);
        }

        if (extractedNumbers.length() > 0) {
            extractedNumbers.setLength(extractedNumbers.length() - 2);
        }
        
        System.out.println("--- PROCESSING RESULT ---");
        System.out.println("Extracted integers: [" + extractedNumbers.toString() + "]");
        System.out.println("Total sum of integers: " + sum);
        System.out.println("-----------------------------------------");
        
        System.out.println("\n--- TEXT AFTER PROCESSING ---");
        System.out.println(originalText);
        System.out.println("(Text remains unchanged as the task only required extraction and summing)");

        scanner.close();
    }
}