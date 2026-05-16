package com.java.learning;

import java.util.Scanner;

public class Console {
    private static Scanner scanner = new Scanner(System.in);

    public static double readNumber(String prompt) {
        System.out.print(prompt);
        return scanner.nextDouble();
    }

    public static double readNumber(String prompt, int min, int max) {
        double number;
        while(true) {
            if(!prompt.isEmpty()) {
                System.out.print(prompt);
            }
            number = scanner.nextDouble();
            if((number < min || number > max)) {
                System.out.println("Enter a number between "+ min + " max "+ max);
                continue;
            }
            break;
        }
        return  number;
    }
}
