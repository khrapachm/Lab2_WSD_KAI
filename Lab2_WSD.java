package com.mycompany.lab2_wsd;

import java.util.Random;
import java.util.Scanner;

public class Lab2_WSD {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter the length of the random number: ");
        int length = scanner.nextInt();

        System.out.print("Enter the digit to remove (0-9): ");
        String digitToRemove = String.valueOf(scanner.nextInt());

        StringBuilder numberGenerator = new StringBuilder();
        
        numberGenerator.append(random.nextInt(9) + 1);
      
        for (int i = 1; i < length; i++) {
            numberGenerator.append(random.nextInt(10));
        }

        String originalNumber = numberGenerator.toString();

        System.out.println("\n--- Processing steps ---");
        System.out.println("1. Original generated number: " + originalNumber);

        String reversedNumber = new StringBuilder(originalNumber).reverse().toString();
        System.out.println("2. Reversed number:           " + reversedNumber);

        String finalResult = reversedNumber.replace(digitToRemove, "");
        
        if (finalResult.isEmpty()) {
            System.out.println("3. Final result:              [Empty] (All digits were removed)");
        } else {
            System.out.println("3. Final result:              " + finalResult);
        }

        scanner.close();
    }
}