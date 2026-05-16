// src/main/java/com/java/learning/Testing.java
package com.java.learning;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class Testing {
    private String name;
    private int value;

    public Testing(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Testing{name='" + name + "', value=" + value + "}";
    }

    public double getMortgageCalculator(int principal, float annualInterest, byte years) {
        float monthlyInterest = annualInterest / 100 / 12;
        int numberOfPayments = years * 12;
        return principal * (monthlyInterest * Math.pow(1 + monthlyInterest, numberOfPayments))
                / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1);
    }

    public String  checkFizzBuzz(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        } else if (number % 3 == 0) {
            return "Fizz";
        } else if (number % 5 == 0) {
            return "Buzz";
        } else {
            return Integer.toString(number);
        }
    }

    public static double readNUmber(Scanner scanner, String prompt, int min, int max) {
        double value;
        while (true) {
            System.out.print(prompt);
            value = scanner.nextDouble();
            if (value >= min && value <= max)
                break;
            System.out.println("Enter a value between " + min + " and " + max);
        }
        return value;
    }

    public static void main(String[] args)
    {
        long viewsCount = 1_234_567_899_999_999L;
        double price = 12.99;
        Testing t = new Testing("hello", 42);
        System.out.println(t + ", viewsCount: " + viewsCount+ " price: " + price);
        t.setValue(t.getValue() + 1);
        Date now = new Date();
        long currentDate = now.getTime();
        System.out.println("now: " + now + ", currentDate: " + currentDate);
        System.out.println("after increment: " + t);
        // This is a comment
        String str = "My nme is selvam";
        String str2 = str;
        System.out.println(str + " : " + str2);
        // Array
        int[] numbers = {1, 2, 3, 4, 5};
        numbers[1] = 10;
        System.out.println(Arrays.toString(numbers));
        double pi =  (double) 10/(double) 3;
        System.out.println("pi: \n" + pi);
        byte b = 100;
        short s = 10000;
        int i = 100000;
        long l = b+s+i;
        System.out.println("l: " + l);
        // NUMBER FORMAT - SINCE NUMBERFORMAT IS ABSTRACT CLASS - SO WE CAN'T CREATE OBJECT FOR IT
        NumberFormat number = NumberFormat.getPercentInstance();
        String formattedNumber = number.format(1234567.89);
        String percet = NumberFormat.getPercentInstance().format(0.01);
        System.out.println("Percent: " + percet);
        System.out.println("Formatted Number: " + formattedNumber);
        // Reading inout from cmd line
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        byte age = input.nextByte();
        input.nextLine(); // Consume the newline character
        System.out.println("age: " + age);
        System.out.print("Enter your name: ");
        String name = input.nextLine().trim();
        System.out.println("name: " + name);
        int principal = 0;
        float annualInterest = 0;
        byte years = 0;
        System.out.println("Mortgage Calculator");
        while (true) {
        System.out.print("Principal ($1K - $1M): ");
            principal = input.nextInt();
            if (principal >= 1000 && principal <= 1_000_000)
                break;
            System.out.println("Enter a value between $1,000 and $1,000,000: ");
        }

        while (true) {
            System.out.print("Annual Interest Rate: ");
            annualInterest = input.nextFloat();
            if (annualInterest > 0 && annualInterest <= 30)
                break;
            System.out.println("Enter a value greater than 0 and less than or equal to 30: ");
        }
        while (true) {
            System.out.print("Period (Years): ");
            years = input.nextByte();
            if (years >= 1 && years <= 30)
                break;
            System.out.println("Enter a value between 1 and 30 ");
        }
        double mortgage = t.getMortgageCalculator(principal, annualInterest, years);
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);
        System.out.println("Mortgage: " + mortgageFormatted);
        String[] nameList = {"Selvam", "Kumar", "Java", "Spring"};
        for(String n : nameList) {
            System.out.println("Name: " + n);
        }
    }
}